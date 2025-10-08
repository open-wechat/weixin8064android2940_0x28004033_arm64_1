package cp0;

import android.view.View;
import com.tencent.mm.R;
import rq0.pb;

/* loaded from: classes6.dex */
public final class z2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f7 f205130d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f205131e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(f7 f7Var, i1 i1Var) {
        super(1);
        this.f205130d = f7Var;
        this.f205131e = i1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        f7 f7Var = this.f205130d;
        if (f7Var.getUserActed$plugin_mj_template_release()) {
            pb pbVarL3 = this.f205131e.L3();
            kotlin.jvm.internal.o.f(pbVarL3, "<get-timelineUIC>(...)");
            String string = f7Var.getContext().getString(R.string.lmk);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            pbVarL3.l4(string, null);
        }
        f7Var.D = false;
        return Boolean.TRUE;
    }
}
