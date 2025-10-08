package sl3;

import com.tencent.mars.smc.SmcLogic;
import com.tencent.mars.smc.SmcProtoBufUtil;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.u2;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import rg0.j1;
import tq4.bi;
import wq4.nm3;
import wq4.x00;
import wq4.y00;

/* loaded from: classes11.dex */
public class h extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.o f357238d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f357239e;

    /* renamed from: f, reason: collision with root package name */
    public u0 f357240f;

    /* renamed from: g, reason: collision with root package name */
    public final x00 f357241g;

    /* renamed from: h, reason: collision with root package name */
    public final int f357242h;

    /* renamed from: i, reason: collision with root package name */
    public final f f357243i = new f(null);

    public h(byte[] bArr, int i16) {
        boolean zN = false;
        this.f357239e = false;
        this.f357241g = null;
        this.f357242h = 0;
        if (bArr == null) {
            throw new NullPointerException("data must not be null");
        }
        this.f357242h = i16;
        if (!a3.s()) {
            zN = j1.b().n();
        } else if (u2.c().f67861n.f67779n != 0) {
            zN = true;
        }
        this.f357239e = zN;
        m2.j("MicroMsg.NetSceneCliReportKV", "isLogin ? %s", Boolean.valueOf(zN));
        if (i16 == 1) {
            try {
                uq4.i iVar = new uq4.i();
                iVar.parseFrom(bArr);
                this.f357241g = SmcProtoBufUtil.toMMReportKvReq(iVar);
            } catch (Exception unused) {
                m2.e("MicroMsg.NetSceneCliReportKV", "parse data error", null);
                j1.i();
                j1.e().j(new i(this));
            }
        } else if (i16 == 2) {
            try {
                uq4.g gVar = new uq4.g();
                gVar.parseFrom(bArr);
                this.f357241g = SmcProtoBufUtil.toMMReportIdkeyReq(gVar);
            } catch (Exception unused2) {
                m2.e("MicroMsg.NetSceneCliReportKV", "parse data error", null);
                j1.i();
                j1.e().j(new j(this));
            }
        }
        x00 x00Var = this.f357241g;
        if (x00Var == null) {
            boolean z16 = x8.f182599a;
            m2.j("MicroMsg.NetSceneCliReportKV", "NetSceneCliReportKV parse req is null, stack[%s]", new c4());
        } else {
            x00Var.f413887i = new nm3();
            this.f357241g.f413887i.f405776d = this.f357243i.b(this.f357242h);
        }
    }

    public final void K(final int i16, final int i17, final String str, final n1 n1Var) {
        if (a3.s()) {
            setHasCallbackToQueue(true);
            zq.g.c(com.tencent.mm.modelbase.j1.class, Integer.valueOf(n1Var.getType()), new zq.o() { // from class: sl3.h$$a
                @Override // zq.o
                public final boolean a(zq.n nVar) {
                    com.tencent.mm.modelbase.j1 j1Var = (com.tencent.mm.modelbase.j1) nVar;
                    if (j1Var != null) {
                        j1Var.onSceneEnd(i16, i17, str, n1Var);
                        return false;
                    }
                    m2.e("MicroMsg.NetSceneCliReportKV", "%s returns null, skip notifying.", j1Var);
                    return false;
                }
            });
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f357240f = u0Var;
        x00 x00Var = this.f357241g;
        if (x00Var == null) {
            m2.e("MicroMsg.NetSceneCliReportKV", "do scene but req is null!", null);
            return -2;
        }
        boolean z16 = this.f357239e;
        if (!z16) {
            x00Var.f413886h = com.tencent.mm.protobuf.g.b(x8.r0());
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66580g = false;
        lVar.f66574a = x00Var;
        lVar.f66575b = new y00();
        int i16 = this.f357242h;
        String str = 1 == i16 ? "/cgi-bin/micromsg-bin/newreportkvcomm" : "/cgi-bin/micromsg-bin/newreportidkey";
        String str2 = 1 == i16 ? "/cgi-bin/micromsg-bin/newreportkvcommrsa" : "/cgi-bin/micromsg-bin/newreportidkeyrsa";
        if (!z16) {
            str = str2;
        }
        lVar.f66576c = str;
        lVar.f66577d = getType();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f357238d = oVarA;
        if (!z16) {
            oVarA.setRsaInfo(new bi("010001", "D8D2AE73FF601B93B1471B35870A1B59D7649EEA815CDD8CE5496BBD0C6CFE19C0E082F4E513B615C6030CCFCE3153E25AA00E8156D0311AF72ABBB9BBEC8B1D3751592234B1A621CA774E2EC50047A93FA0BC60DF0C10E8A65C3B29D13167EC217FC6A29034494870705CBF4AC929FBA0E1E656A8F8B50E779AD89BB4EEF6FF", 125));
            this.f357238d.f66624e = 1;
        }
        int iDispatch = dispatch(sVar, this.f357238d, this);
        if (iDispatch < 0) {
            m2.j("MicroMsg.NetSceneCliReportKV", "mark all failed. do scene %d", Integer.valueOf(iDispatch));
            try {
                SmcLogic.OnReportResp(3, -1, null, i16);
            } catch (Exception e16) {
                m2.e("MicroMsg.NetSceneCliReportKV", "updateReportStrategy failed  hash:%d  , ex:%s", Integer.valueOf(hashCode()), c4.c(e16));
            }
        }
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        boolean z16 = this.f357239e;
        int i16 = this.f357242h;
        return !z16 ? 1 == i16 ? 997 : 987 : 1 == i16 ? 996 : 986;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (!a3.s() && (j1.n() == null || j1.n().f345592b == null || j1.n().f345592b.f66669d == null)) {
            m2.f("MicroMsg.NetSceneCliReportKV", "null == MMCore.getNetSceneQueue().getDispatcher(), can't give response to kvcomm.", null);
            this.f357240f.onSceneEnd(i17, i18, str, this);
            return;
        }
        int i19 = this.f357242h;
        if (i17 != 0) {
            m2.e("MicroMsg.NetSceneCliReportKV", "get cli_report_kv strategy err, errType:" + i17 + ", errCode:" + i18, null);
            SmcLogic.OnReportResp(i17, i18, null, i19);
            this.f357240f.onSceneEnd(i17, i18, str, this);
            K(i17, i18, str, this);
            return;
        }
        y00 y00Var = (y00) this.f357238d.f66621b.f66604a;
        this.f357243i.c(y00Var.f414815q, i19);
        try {
        } catch (Exception e16) {
            Integer numValueOf = Integer.valueOf(hashCode());
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.NetSceneCliReportKV", "updateReportStrategy failed  hash:%d  , ex:%s", numValueOf, c4.c(e16));
        }
        if (i19 != 1) {
            if (i19 == 2) {
                SmcLogic.OnReportResp(0, 0, SmcProtoBufUtil.toSmcReportIdkeyResp(y00Var).toByteArray(), i19);
            }
            this.f357240f.onSceneEnd(i17, i18, str, this);
            K(i17, i18, str, this);
        }
        SmcLogic.OnReportResp(0, 0, SmcProtoBufUtil.toSmcReportKvResp(y00Var).toByteArray(), i19);
        this.f357240f.onSceneEnd(i17, i18, str, this);
        K(i17, i18, str, this);
    }
}
