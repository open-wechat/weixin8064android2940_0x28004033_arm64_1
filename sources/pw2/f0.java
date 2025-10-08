package pw2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import vt2.l1;

/* loaded from: classes9.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public t0 f331272a;

    /* renamed from: b, reason: collision with root package name */
    public final j f331273b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f331274c;

    /* renamed from: d, reason: collision with root package name */
    public final dw2.a0 f331275d;

    /* renamed from: e, reason: collision with root package name */
    public final iw2.t f331276e;

    /* renamed from: f, reason: collision with root package name */
    public final d0 f331277f;

    /* renamed from: g, reason: collision with root package name */
    public final ht4.o0 f331278g;

    /* renamed from: h, reason: collision with root package name */
    public final ht4.o0 f331279h;

    public f0(t0 t0Var, j adapter) {
        kotlin.jvm.internal.o.g(adapter, "adapter");
        this.f331272a = t0Var;
        this.f331273b = adapter;
        this.f331274c = true;
        this.f331275d = (dw2.a0) bv4.n0.c(dw2.a0.class);
        this.f331276e = ((cw2.m0) bv4.n0.c(cw2.m0.class)).ya();
        this.f331277f = new d0(this);
        this.f331278g = new a0(this);
        this.f331279h = new c0(this);
    }

    public final void a() {
        m2.j("GameLife.ConversationPresenter", "checkHistoryConversation", null);
        l1 l1Var = (l1) bv4.n0.c(l1.class);
        u uVar = new u(this);
        com.tencent.mm.plugin.game.p0 p0Var = (com.tencent.mm.plugin.game.p0) l1Var;
        p0Var.getClass();
        if (((Boolean) rg0.j1.u().d().m(y2.USERINFO_GAME_LIFE_HISTORY_DELETED_BOOLEAN, Boolean.FALSE)).booleanValue()) {
            uVar.a(null);
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).g(new com.tencent.mm.plugin.game.r0(p0Var, uVar));
    }
}
