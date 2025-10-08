package sl3;

import bv4.n0;
import com.tencent.mars.smc.SmcLogic;
import com.tencent.mars.smc.SmcProtoBufUtil;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.jsapi.p6;
import com.tencent.mm.plugin.appbrand.jsapi.r6;
import com.tencent.mm.plugin.zero.t0;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import rg0.j1;
import tq4.bi;
import wq4.d43;
import wq4.e43;
import wq4.nm3;

/* loaded from: classes11.dex */
public class l extends n1 implements l0 {

    /* renamed from: h */
    public static boolean f357255h;

    /* renamed from: i */
    public static final Object f357256i = new Object();

    /* renamed from: d */
    public com.tencent.mm.modelbase.o f357257d;

    /* renamed from: e */
    public u0 f357258e;

    /* renamed from: f */
    public final d43 f357259f;

    /* renamed from: g */
    public final f f357260g;

    public l(byte[] bArr) {
        this.f357259f = null;
        f fVar = new f(null);
        this.f357260g = fVar;
        synchronized (f357256i) {
            f357255h = true;
        }
        d43 mMGetStrategyReq = SmcProtoBufUtil.toMMGetStrategyReq();
        this.f357259f = mMGetStrategyReq;
        if (mMGetStrategyReq != null) {
            nm3 nm3Var = new nm3();
            mMGetStrategyReq.f397081n = nm3Var;
            nm3Var.f405776d = fVar.b(0);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f357258e = u0Var;
        boolean zN = j1.b().n();
        d43 d43Var = this.f357259f;
        if (!zN) {
            d43Var.f397077g = com.tencent.mm.protobuf.g.b(x8.r0());
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66580g = false;
        lVar.f66574a = d43Var;
        lVar.f66575b = new e43();
        lVar.f66576c = zN ? "/cgi-bin/micromsg-bin/getkvidkeystrategy" : "/cgi-bin/micromsg-bin/getkvidkeystrategyrsa";
        lVar.f66577d = getType();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f357257d = oVarA;
        if (!zN) {
            oVarA.setRsaInfo(new bi("010001", "D8D2AE73FF601B93B1471B35870A1B59D7649EEA815CDD8CE5496BBD0C6CFE19C0E082F4E513B615C6030CCFCE3153E25AA00E8156D0311AF72ABBB9BBEC8B1D3751592234B1A621CA774E2EC50047A93FA0BC60DF0C10E8A65C3B29D13167EC217FC6A29034494870705CBF4AC929FBA0E1E656A8F8B50E779AD89BB4EEF6FF", 125));
            this.f357257d.f66624e = 1;
        }
        int iDispatch = dispatch(sVar, this.f357257d, this);
        if (iDispatch < 0) {
            m2.j("MicroMsg.NetSceneGetCliKVStrategy", "mark all failed. do scene %d", Integer.valueOf(iDispatch));
            try {
                SmcLogic.OnStrategyResp(3, -1, null, 1);
                SmcLogic.OnStrategyResp(3, -1, null, 2);
                ((t0) n0.c(t0.class)).E3(3, -1, null, 1);
                ((t0) n0.c(t0.class)).E3(3, -1, null, 2);
                synchronized (f357256i) {
                    f357255h = false;
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.NetSceneGetCliKVStrategy", "onReportStrategyResp failed  hash:%d  , ex:%s", Integer.valueOf(hashCode()), c4.c(e16));
            }
        }
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return j1.b().n() ? r6.CTRL_INDEX : p6.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (j1.n().f345592b == null || j1.n().f345592b.f66669d == null) {
            m2.f("MicroMsg.NetSceneGetCliKVStrategy", "null == network().getNetSceneQueue().getDispatcher(), can't give response to kvcomm.", null);
            this.f357258e.onSceneEnd(i17, i18, str, this);
            return;
        }
        if (i17 != 0) {
            m2.e("MicroMsg.NetSceneGetCliKVStrategy", "get report strategy err, errType:" + i17 + ", errCode:" + i18, null);
            SmcLogic.OnStrategyResp(i17, i18, null, 1);
            SmcLogic.OnStrategyResp(i17, i18, null, 2);
            ((t0) n0.c(t0.class)).E3(0, 0, null, 1);
            ((t0) n0.c(t0.class)).E3(0, 0, null, 2);
            this.f357258e.onSceneEnd(i17, i18, str, this);
            synchronized (f357256i) {
                f357255h = false;
            }
            return;
        }
        e43 e43Var = (e43) this.f357257d.f66621b.f66604a;
        this.f357260g.c(e43Var.f397913w, 0);
        try {
            uq4.f smcKVStrategyResp = SmcProtoBufUtil.toSmcKVStrategyResp(e43Var);
            uq4.c smcIdkeyStrategyResp = SmcProtoBufUtil.toSmcIdkeyStrategyResp(e43Var);
            SmcLogic.OnStrategyResp(0, 0, smcKVStrategyResp.toByteArray(), 1);
            SmcLogic.OnStrategyResp(0, 0, smcIdkeyStrategyResp.toByteArray(), 2);
            ((t0) n0.c(t0.class)).E3(0, 0, smcKVStrategyResp.toByteArray(), 1);
            ((t0) n0.c(t0.class)).E3(0, 0, smcIdkeyStrategyResp.toByteArray(), 2);
        } catch (Exception e16) {
            Integer numValueOf = Integer.valueOf(hashCode());
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.NetSceneGetCliKVStrategy", "onReportStrategyResp failed  hash:%d  , ex:%s", numValueOf, c4.c(e16));
        }
        this.f357258e.onSceneEnd(i17, i18, str, this);
        synchronized (f357256i) {
            f357255h = false;
        }
    }
}
