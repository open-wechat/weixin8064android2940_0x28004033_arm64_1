package cp0;

import android.view.View;
import com.tencent.mm.R;
import rq0.pb;

/* loaded from: classes6.dex */
public final class y1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f205116d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f205117e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(d dVar, i1 i1Var) {
        super(1);
        this.f205116d = dVar;
        this.f205117e = i1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        d dVar = this.f205116d;
        if (dVar.getUserActed$plugin_mj_template_release()) {
            pb pbVarL3 = this.f205117e.L3();
            kotlin.jvm.internal.o.f(pbVarL3, "<get-timelineUIC>(...)");
            String string = dVar.getContext().getString(R.string.lm_);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            pbVarL3.l4(string, null);
        }
        dVar.D = false;
        return Boolean.TRUE;
    }
}
