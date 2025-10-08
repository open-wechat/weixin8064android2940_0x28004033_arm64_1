package cp0;

import com.tencent.mm.R;
import rq0.pb;

/* loaded from: classes6.dex */
public final class f2 implements com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a7 f204793a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i1 f204794b;

    public f2(a7 a7Var, i1 i1Var) {
        this.f204793a = a7Var;
        this.f204794b = i1Var;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.o
    public void onResult(Object result) {
        kotlin.jvm.internal.o.g(result, "result");
        a7 a7Var = this.f204793a;
        if (a7Var.getUserActed$plugin_mj_template_release() && a7Var.getShouldTakeSnapshotWhenClose$plugin_mj_template_release()) {
            pb pbVarL3 = this.f204794b.L3();
            kotlin.jvm.internal.o.f(pbVarL3, "<get-timelineUIC>(...)");
            String string = a7Var.getContext().getString(R.string.lmh);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            pbVarL3.l4(string, null);
        }
    }
}
