package dv0;

import com.tencent.mars.comm.WakerLock;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import tq4.uh;
import tq4.vh;
import wq4.ml4;

/* loaded from: classes11.dex */
public class v0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f216447d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.network.v0 f216448e;

    /* renamed from: f, reason: collision with root package name */
    public final ml4 f216449f;

    /* renamed from: g, reason: collision with root package name */
    public final WakerLock f216450g;

    public v0(ml4 ml4Var) {
        this.f216449f = ml4Var;
        WakerLock wakerLock = new WakerLock(a3.f181960a, "MicroMsg.NetSceneSynCheck");
        this.f216450g = wakerLock;
        wakerLock.lock(3000L, "NetSceneSynCheck");
        u0 u0Var = new u0();
        this.f216448e = u0Var;
        rg0.j1.i();
        if (rg0.j1.u() != null) {
            rg0.j1.i();
            if (rg0.j1.u().d() != null) {
                ((uh) u0Var.getReqObj()).f366673a = e2.f216291a.a();
                uh uhVar = (uh) u0Var.getReqObj();
                rg0.j1.i();
                uhVar.f366676d = rg0.j1.b().h();
                ((uh) u0Var.getReqObj()).f366674b = tq4.a.a(a3.f181960a);
                ((uh) u0Var.getReqObj()).f366675c = vs4.c.f385905a ? 1 : 2;
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSynCheck", "[arthurdan.NetSceneSynCheckCrash] Notice!!! MMCore.getAccStg() is null", null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f216447d = u0Var;
        int iDispatch = dispatch(sVar, this.f216448e, this);
        if (iDispatch == -1) {
            WakerLock wakerLock = this.f216450g;
            if (wakerLock.isLocking()) {
                wakerLock.unLock();
            }
        }
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public long getReturnTimeout() {
        return 240000L;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 39;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        vh vhVar = (vh) v0Var.getRespObj();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSynCheck", "new syncCheck complete, selector=" + vhVar.f366683a, null);
        if (rg0.j1.a() && !rg0.m.s()) {
            byte[] bArr2 = ((uh) v0Var.getReqObj()).f366677e;
            if (x8.M0(bArr2)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSynCheck", "onGYNetEnd md5 is null", null);
            }
            vhVar.f366686d = bArr2;
            ((com.tencent.mm.plugin.zero.y0) ((eo4.f) bv4.n0.c(eo4.f.class))).da().c(vhVar.f366683a, 2, vhVar.a(), this.f216449f);
        }
        this.f216447d.onSceneEnd(i17, i18, str, this);
        this.f216450g.unLock();
    }

    @Override // com.tencent.mm.modelbase.n1
    public boolean uniqueInNetsceneQueue() {
        return true;
    }
}
