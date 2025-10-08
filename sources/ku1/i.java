package ku1;

import com.tencent.mm.autogen.mmdata.rpt.EmoticonStoreActionStruct;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;
import wq4.xe3;

/* loaded from: classes10.dex */
public final class i implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final int f294083d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.plugin.emoji.model.q f294084e;

    /* renamed from: f, reason: collision with root package name */
    public du1.v f294085f;

    /* renamed from: g, reason: collision with root package name */
    public du1.l f294086g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f294087h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f294088i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f294089m;

    /* renamed from: n, reason: collision with root package name */
    public long f294090n;

    /* renamed from: o, reason: collision with root package name */
    public final EmoticonStoreActionStruct f294091o = EmojiLogic.b();

    /* renamed from: p, reason: collision with root package name */
    public final androidx.lifecycle.j0 f294092p = new androidx.lifecycle.j0();

    /* renamed from: q, reason: collision with root package name */
    public final int f294093q = 1;

    /* renamed from: r, reason: collision with root package name */
    public final int f294094r = 2;

    /* renamed from: s, reason: collision with root package name */
    public final int f294095s = 3;

    /* renamed from: t, reason: collision with root package name */
    public final int f294096t = 4;

    /* renamed from: u, reason: collision with root package name */
    public final int f294097u = 5;

    /* renamed from: v, reason: collision with root package name */
    public final int f294098v = 6;

    /* renamed from: w, reason: collision with root package name */
    public final s70.e f294099w = new g(this);

    public i(int i16) {
        this.f294083d = i16;
    }

    public final void a() {
        if (this.f294085f == null) {
            m2.j("MicroMsg.EmojiStoreV3HomeBaseDataRepo", "requestNetGetStoreRecList failed, mGetStoreRecListNetScene null", null);
            return;
        }
        m2.j("MicroMsg.EmojiStoreV3HomeBaseDataRepo", "ready to doScene NetSceneGetEmotionStoreRecList", null);
        this.f294088i = true;
        j1.n().f345592b.g(this.f294085f);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        xe3 xe3Var = null;
        m2.j("MicroMsg.EmojiStoreV3HomeBaseDataRepo", "onSceneEnd errType:" + i16 + ",errCode:" + i17 + ",errMsg:" + str, null);
        this.f294092p.setValue(Integer.valueOf(this.f294094r));
        if (n1Var == null) {
            m2.j("MicroMsg.EmojiStoreV3HomeBaseDataRepo", "onSceneEnd scene null", null);
            return;
        }
        if (n1Var.getType() != 6910) {
            m2.s("MicroMsg.EmojiStoreV3HomeBaseDataRepo", "unknow scene type.", null);
            return;
        }
        if (!(n1Var instanceof du1.v)) {
            m2.j("MicroMsg.EmojiStoreV3HomeBaseDataRepo", "sceneType:6910,scene cast NetSceneGetEmotionStoreRecList Failed", null);
            return;
        }
        this.f294088i = false;
        if (!(i16 == 0 || i16 == 4)) {
            if (this.f294089m) {
                return;
            }
            this.f294092p.setValue(Integer.valueOf(this.f294096t));
            return;
        }
        this.f294092p.setValue(Integer.valueOf(this.f294098v));
        com.tencent.mm.modelbase.o oVar = ((du1.v) n1Var).f216150d;
        if (oVar != null) {
            com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
            if (fVar instanceof xe3) {
                xe3Var = (xe3) fVar;
            }
        }
        if (xe3Var == null && !this.f294089m) {
            this.f294092p.setValue(Integer.valueOf(this.f294096t));
        }
        this.f294084e = new com.tencent.mm.plugin.emoji.model.q(xe3Var);
        if (i17 != 0) {
            this.f294092p.setValue(Integer.valueOf(this.f294095s));
        } else {
            this.f294092p.setValue(Integer.valueOf(this.f294093q));
            ((rd5.t0) rd5.t0.f344539d).p(new h(xe3Var, this));
        }
    }
}
