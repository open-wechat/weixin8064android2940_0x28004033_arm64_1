package cp0;

import com.tencent.mm.R;
import rq0.pb;

/* loaded from: classes6.dex */
public final class o3 implements com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f204956a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i1 f204957b;

    public o3(f fVar, i1 i1Var) {
        this.f204956a = fVar;
        this.f204957b = i1Var;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.o
    public void onResult(Object result) {
        kotlin.jvm.internal.o.g(result, "result");
        f fVar = this.f204956a;
        if (fVar.getUserActed$plugin_mj_template_release() && fVar.getShouldTakeSnapshotWhenClose$plugin_mj_template_release()) {
            pb pbVarL3 = this.f204957b.L3();
            kotlin.jvm.internal.o.f(pbVarL3, "<get-timelineUIC>(...)");
            String string = fVar.getContext().getString(R.string.lm8);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            pbVarL3.l4(string, null);
        }
    }
}
