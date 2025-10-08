package bs0;

import j1.u2;
import ph5.c1;

/* loaded from: classes6.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f17637d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f17638e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f17639f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u2 f17640g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(u2 u2Var, boolean z16, h0 h0Var, u2 u2Var2) {
        super(0);
        this.f17637d = u2Var;
        this.f17638e = z16;
        this.f17639f = h0Var;
        this.f17640g = u2Var2;
    }

    @Override // di5.a
    public Object invoke() {
        this.f17640g.setValue(a.f17580e);
        this.f17637d.setValue(Boolean.valueOf(!this.f17638e));
        t tVar = (t) this.f17639f;
        d0 d0Var = tVar.f17674a;
        if (d0Var.K3().f65664f) {
            lq1.a.b(tVar.f17675b, "view_clk", c1.j(new oh5.l("view_id", "edit_page_music_button"), new oh5.l("post_scene", 1), new oh5.l("editid", d0Var.f17603r), new oh5.l("comment_scene", 132), new oh5.l("behaviour_session_id", ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya())), ph5.b0.c(25496), false, true);
        }
        return oh5.f0.f319900a;
    }
}
