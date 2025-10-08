package bg2;

import java.util.Map;

/* loaded from: classes9.dex */
public final class y0 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q1 f15668a;

    public y0(q1 q1Var) {
        this.f15668a = q1Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        q1 q1Var = this.f15668a;
        return ph5.c1.j(new oh5.l("behaviour_session_id", q1Var.a().getString(0)), new oh5.l("finder_context_id", q1Var.a().getString(1)), new oh5.l("finder_tab_context_id", q1Var.a().getString(2)));
    }
}
