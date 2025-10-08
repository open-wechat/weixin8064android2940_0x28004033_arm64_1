package cp0;

import com.tencent.mm.R;
import rq0.pb;

/* loaded from: classes6.dex */
public final class v1 implements com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fp0.u f205071a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i1 f205072b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ fp0.w f205073c;

    public v1(fp0.u uVar, i1 i1Var, fp0.w wVar) {
        this.f205071a = uVar;
        this.f205072b = i1Var;
        this.f205073c = wVar;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.o
    public void onResult(Object result) {
        kotlin.jvm.internal.o.g(result, "result");
        fp0.u uVar = this.f205071a;
        boolean userActed$plugin_mj_template_release = uVar.getUserActed$plugin_mj_template_release();
        i1 i1Var = this.f205072b;
        if (userActed$plugin_mj_template_release && uVar.getShouldTakeSnapshotWhenClose$plugin_mj_template_release()) {
            pb pbVarL3 = i1Var.L3();
            kotlin.jvm.internal.o.f(pbVarL3, "<get-timelineUIC>(...)");
            String string = uVar.getContext().getString(R.string.lm6);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            pbVarL3.l4(string, null);
        }
        i1Var.g4().f299029d.removeObserver(this.f205073c);
    }
}
