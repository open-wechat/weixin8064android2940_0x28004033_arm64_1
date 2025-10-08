package kp0;

import com.tencent.mm.R;
import cp0.i1;
import rq0.pb;

/* loaded from: classes6.dex */
public final class m implements com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f293424a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i1 f293425b;

    public m(f0 f0Var, i1 i1Var) {
        this.f293424a = f0Var;
        this.f293425b = i1Var;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.o
    public void onResult(Object result) {
        kotlin.jvm.internal.o.g(result, "result");
        f0 f0Var = this.f293424a;
        if (f0Var.getUserActed$plugin_mj_template_release() && f0Var.getShouldTakeSnapshotWhenClose$plugin_mj_template_release()) {
            pb pbVarL3 = this.f293425b.L3();
            kotlin.jvm.internal.o.f(pbVarL3, "<get-timelineUIC>(...)");
            String string = f0Var.getContext().getString(R.string.m1s);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            pbVarL3.l4(string, null);
        }
    }
}
