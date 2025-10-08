package sl3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;
import wq4.a03;
import wq4.b03;
import wq4.p0;
import wq4.q0;

/* loaded from: classes4.dex */
public class k extends n1 implements l0 {

    /* renamed from: h, reason: collision with root package name */
    public static final Object f357250h = new Object();

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.o f357251d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f357252e;

    /* renamed from: f, reason: collision with root package name */
    public final a03 f357253f;

    /* renamed from: g, reason: collision with root package name */
    public q0 f357254g;

    public k(int i16, int i17) {
        this.f357253f = null;
        K(true);
        p0 p0Var = new p0();
        a03 a03Var = new a03();
        this.f357253f = a03Var;
        try {
            p0Var.f406931d = i16;
            p0Var.f406932e = i17;
            a03Var.f394339d = p0Var;
        } catch (Exception unused) {
            m2.e("MicroMsg.NetSceneGetAPMStrategy", "parse data error", null);
        }
    }

    public void K(boolean z16) {
        synchronized (f357250h) {
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f357252e = u0Var;
        if (!j1.b().n()) {
            m2.s("MicroMsg.NetSceneGetAPMStrategy", "get mrs strategy must go after login", null);
            return -1;
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66580g = false;
        lVar.f66574a = this.f357253f;
        lVar.f66575b = new b03();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getapmstrategy";
        lVar.f66577d = 914;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f357251d = oVarA;
        int iDispatch = dispatch(sVar, oVarA, this);
        if (iDispatch < 0) {
            m2.j("MicroMsg.NetSceneGetAPMStrategy", "mark all failed. do scene %d", Integer.valueOf(iDispatch));
            try {
                this.f357254g = null;
                K(false);
            } catch (Exception e16) {
                m2.e("MicroMsg.NetSceneGetAPMStrategy", "onStrategyResp failed  hash:%d  , ex:%s", Integer.valueOf(hashCode()), c4.c(e16));
            }
        }
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 914;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        try {
            this.f357254g = null;
            if (j1.n().f345592b != null && j1.n().f345592b.f66669d != null) {
                if (i17 == 0) {
                    this.f357254g = ((b03) this.f357251d.f66621b.f66604a).f395202d;
                    this.f357252e.onSceneEnd(i17, i18, str, this);
                    return;
                }
                m2.e("MicroMsg.NetSceneGetAPMStrategy", "get report strategy err, errType:" + i17 + ", errCode:" + i18, null);
                this.f357252e.onSceneEnd(i17, i18, str, this);
                return;
            }
            m2.f("MicroMsg.NetSceneGetAPMStrategy", "null == network().getNetSceneQueue().getDispatcher(), can't give response to kvcomm.", null);
            this.f357252e.onSceneEnd(i17, i18, str, this);
        } finally {
            K(false);
        }
    }
}
