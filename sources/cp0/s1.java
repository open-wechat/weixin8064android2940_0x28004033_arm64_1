package cp0;

import com.tencent.mm.R;
import rq0.pb;

/* loaded from: classes6.dex */
public final class s1 implements com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ip0.g f205023a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i1 f205024b;

    public s1(ip0.g gVar, i1 i1Var) {
        this.f205023a = gVar;
        this.f205024b = i1Var;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.o
    public void onResult(Object result) {
        kotlin.jvm.internal.o.g(result, "result");
        ip0.g gVar = this.f205023a;
        if (gVar.getUserActed$plugin_mj_template_release() && gVar.getShouldTakeSnapshotWhenClose$plugin_mj_template_release()) {
            pb pbVarL3 = this.f205024b.L3();
            kotlin.jvm.internal.o.f(pbVarL3, "<get-timelineUIC>(...)");
            String string = gVar.getContext().getString(R.string.f48334lm2);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            pbVarL3.l4(string, null);
        }
    }
}
