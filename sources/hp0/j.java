package hp0;

import com.tencent.mm.R;
import cp0.i1;
import rq0.pb;

/* loaded from: classes6.dex */
public final class j implements com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f263842a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i1 f263843b;

    public j(q qVar, i1 i1Var) {
        this.f263842a = qVar;
        this.f263843b = i1Var;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.o
    public void onResult(Object result) {
        kotlin.jvm.internal.o.g(result, "result");
        q qVar = this.f263842a;
        if (qVar.getUserActed$plugin_mj_template_release() && qVar.getShouldTakeSnapshotWhenClose$plugin_mj_template_release()) {
            i1 i1Var = this.f263843b;
            pb pbVarL3 = i1Var.L3();
            kotlin.jvm.internal.o.f(pbVarL3, "<get-timelineUIC>(...)");
            String string = i1Var.getContext().getString(R.string.lmg);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            pbVarL3.l4(string, null);
        }
    }
}
