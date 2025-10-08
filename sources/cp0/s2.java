package cp0;

import android.view.View;
import com.tencent.mm.R;
import rq0.pb;

/* loaded from: classes6.dex */
public final class s2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a7 f205025d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f205026e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(a7 a7Var, i1 i1Var) {
        super(1);
        this.f205025d = a7Var;
        this.f205026e = i1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        a7 a7Var = this.f205025d;
        if (a7Var.getUserActed$plugin_mj_template_release()) {
            pb pbVarL3 = this.f205026e.L3();
            kotlin.jvm.internal.o.f(pbVarL3, "<get-timelineUIC>(...)");
            String string = a7Var.getContext().getString(R.string.lmh);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            pbVarL3.l4(string, null);
        }
        a7Var.D = false;
        return Boolean.TRUE;
    }
}
