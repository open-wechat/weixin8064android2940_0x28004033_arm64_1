package hp0;

import android.view.View;
import com.tencent.mm.R;
import cp0.i1;
import rq0.pb;

/* loaded from: classes6.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f263838d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f263839e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(q qVar, i1 i1Var) {
        super(1);
        this.f263838d = qVar;
        this.f263839e = i1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        q qVar = this.f263838d;
        if (qVar.getUserActed$plugin_mj_template_release()) {
            i1 i1Var = this.f263839e;
            pb pbVarL3 = i1Var.L3();
            kotlin.jvm.internal.o.f(pbVarL3, "<get-timelineUIC>(...)");
            String string = i1Var.getContext().getString(R.string.lmg);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            pbVarL3.l4(string, null);
        }
        qVar.D = false;
        return Boolean.TRUE;
    }
}
