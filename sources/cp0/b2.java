package cp0;

import com.tencent.mm.R;
import rq0.pb;

/* loaded from: classes6.dex */
public final class b2 implements com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f204735a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i1 f204736b;

    public b2(d dVar, i1 i1Var) {
        this.f204735a = dVar;
        this.f204736b = i1Var;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.o
    public void onResult(Object result) {
        kotlin.jvm.internal.o.g(result, "result");
        d dVar = this.f204735a;
        if (dVar.getUserActed$plugin_mj_template_release() && dVar.getShouldTakeSnapshotWhenClose$plugin_mj_template_release()) {
            pb pbVarL3 = this.f204736b.L3();
            kotlin.jvm.internal.o.f(pbVarL3, "<get-timelineUIC>(...)");
            String string = dVar.getContext().getString(R.string.lm_);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            pbVarL3.l4(string, null);
        }
    }
}
