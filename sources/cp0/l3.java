package cp0;

import android.view.View;
import com.tencent.mm.R;
import rq0.pb;

/* loaded from: classes6.dex */
public final class l3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f204900d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f204901e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(f fVar, i1 i1Var) {
        super(1);
        this.f204900d = fVar;
        this.f204901e = i1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        f fVar = this.f204900d;
        if (fVar.getUserActed$plugin_mj_template_release()) {
            pb pbVarL3 = this.f204901e.L3();
            kotlin.jvm.internal.o.f(pbVarL3, "<get-timelineUIC>(...)");
            String string = fVar.getContext().getString(R.string.lm8);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            pbVarL3.l4(string, null);
        }
        fVar.D = false;
        return Boolean.TRUE;
    }
}
