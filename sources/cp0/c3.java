package cp0;

import com.tencent.mm.R;
import rq0.pb;

/* loaded from: classes6.dex */
public final class c3 implements com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f7 f204752a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i1 f204753b;

    public c3(f7 f7Var, i1 i1Var) {
        this.f204752a = f7Var;
        this.f204753b = i1Var;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.o
    public void onResult(Object result) {
        kotlin.jvm.internal.o.g(result, "result");
        f7 f7Var = this.f204752a;
        if (f7Var.getUserActed$plugin_mj_template_release() && f7Var.getShouldTakeSnapshotWhenClose$plugin_mj_template_release()) {
            pb pbVarL3 = this.f204753b.L3();
            kotlin.jvm.internal.o.f(pbVarL3, "<get-timelineUIC>(...)");
            String string = f7Var.getContext().getString(R.string.lmk);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            pbVarL3.l4(string, null);
        }
    }
}
