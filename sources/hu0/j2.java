package hu0;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z7;
import java.util.HashMap;
import java.util.Map;
import wq4.nh5;
import wq4.u23;
import wq4.v23;
import wq4.yp;
import wq4.zp;

/* loaded from: classes11.dex */
public class j2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: i, reason: collision with root package name */
    public static long f265001i;

    /* renamed from: m, reason: collision with root package name */
    public static final Map f265002m = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f265003d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f265004e;

    /* renamed from: g, reason: collision with root package name */
    public final int f265006g;

    /* renamed from: f, reason: collision with root package name */
    public long f265005f = 0;

    /* renamed from: h, reason: collision with root package name */
    public String f265007h = "";

    public j2(int i16) {
        this.f265006g = 0;
        Integer numValueOf = Integer.valueOf(i16);
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetCDNDns", "summersafecdn init Scene:%d  [%s]", numValueOf, new c4());
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new u23();
        lVar.f66575b = new v23();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getcdndns";
        lVar.f66577d = 379;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f265003d = oVarA;
        this.f265006g = i16;
        u23 u23Var = (u23) oVarA.f66620a.f66594a;
        u23Var.f411241d = "";
        u23Var.f411242e = i16;
    }

    public CdnLogic.CdnInfoParams K(yp ypVar) {
        CdnLogic.CdnInfoParams cdnInfoParams = new CdnLogic.CdnInfoParams();
        cdnInfoParams.c2CretryIntervalMs = ypVar.f415388f;
        cdnInfoParams.c2CrwtimeoutMs = ypVar.f415390h;
        cdnInfoParams.c2CshowErrorDelayMs = ypVar.f415386d;
        cdnInfoParams.snsretryIntervalMs = ypVar.f415389g;
        cdnInfoParams.snsrwtimeoutMs = ypVar.f415391i;
        cdnInfoParams.snsshowErrorDelayMs = ypVar.f415387e;
        return cdnInfoParams;
    }

    public final String L() {
        String str;
        if (!w4.s(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            return null;
        }
        if (w4.y(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            boolean z16 = com.tencent.mm.app.x.INSTANCE.f51246n;
            str = "wifi_";
        } else {
            str = "mobile_" + w4.l(com.tencent.mm.sdk.platformtools.a3.f181960a) + "_" + w4.g(com.tencent.mm.sdk.platformtools.a3.f181960a);
        }
        if (str == null || str.length() < 2) {
            return null;
        }
        String str2 = String.format("%x", Integer.valueOf(str.hashCode()));
        StringBuilder sb6 = new StringBuilder();
        c3 c3VarIa = c3.Ia();
        c3VarIa.getClass();
        rg0.j1.b().c();
        String str3 = rg0.j1.u().h() + "cdndnsinfo/";
        if (!c3VarIa.f264880p) {
            z7 z7VarA = z7.a(str3);
            String str4 = z7VarA.f199965f;
            if (str4 != null) {
                String strK = e8.k(str4, false, false);
                if (!str4.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            com.tencent.mm.vfs.b3 b3Var = com.tencent.mm.vfs.a3.f199467a;
            com.tencent.mm.vfs.z2 z2VarO = b3Var.o(z7VarA, null);
            if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
                com.tencent.mm.vfs.z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
                if (z2VarO2.a()) {
                    z2VarO2.f199952a.t(z2VarO2.f199953b);
                }
            }
            c3VarIa.f264880p = true;
        }
        sb6.append(str3);
        sb6.append(str2);
        return sb6.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b8  */
    @Override // com.tencent.mm.modelbase.n1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int doScene(com.tencent.mm.network.s r23, com.tencent.mm.modelbase.u0 r24) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hu0.j2.doScene(com.tencent.mm.network.s, com.tencent.mm.modelbase.u0):int");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 379;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        byte[] bArrD;
        byte[] bArrD2;
        int i19;
        int i26;
        v23 v23Var = (v23) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        if (i17 != 0 || i18 != 0 || v23Var.f412167d == null) {
            ql3.f.INSTANCE.c(10769, -10004, 0, Long.valueOf(this.f265005f));
            Object[] objArr = new Object[3];
            objArr[0] = Integer.valueOf(i17);
            objArr[1] = Integer.valueOf(i18);
            objArr[2] = Boolean.valueOf(v23Var.f412167d == null);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneGetCDNDns", "onGYNetEnd: [%d ,%d]  info is null :%b", objArr);
            this.f265004e.onSceneEnd(i17, i18, str, this);
            return;
        }
        String strL = L();
        if (!x8.K0(strL) && !x8.K0(this.f265007h) && !strL.equals(this.f265007h)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetCDNDns", "summersafecdn onGYNetEnd revised cacheFullPath[%s] to [%s]", strL, this.f265007h);
            ql3.f.INSTANCE.idkeyStat(546L, 6L, 1L, true);
        }
        ((HashMap) f265002m).clear();
        nh5 nh5Var = v23Var.f412170g;
        if (nh5Var == null || (i26 = nh5Var.f405658d) <= 0) {
            bArrD = null;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetCDNDns", "summersafecdn onGYNetEnd cdnrule:%d", Integer.valueOf(i26));
            bArrD = yy0.j1.d(v23Var.f412170g);
        }
        nh5 nh5Var2 = v23Var.f412171h;
        if (nh5Var2 == null || (i19 = nh5Var2.f405658d) <= 0) {
            bArrD2 = null;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetCDNDns", "summersafecdn onGYNetEnd safecdnrule:%d", Integer.valueOf(i19));
            bArrD2 = yy0.j1.d(v23Var.f412171h);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetCDNDns", "summersafecdn onGYNetEnd FakeDnsInfo:%s netlabel:%s", v23Var.f412172i, v0Var.getRespObj().getProfile().f401052u);
        zp zpVar = v23Var.f412172i;
        if (zpVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetCDNDns", "summersafecdn onGYNetEnd FakeDnsInfo FakeUin:%d NewAuthKey:%s", Integer.valueOf(zpVar.f416282e), v23Var.f412172i.f416288n);
        }
        if (!c3.Ka().g(v23Var.f412167d, v23Var.f412168e, v23Var.f412169f, bArrD, bArrD2, v23Var.f412172i, v0Var.getRespObj().getProfile().f401052u)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneGetCDNDns", "onGYNetEnd setCDNDnsInfo failed ", null);
            this.f265004e.onSceneEnd(i17, i18, str, this);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetCDNDns", "getcdndns defaultcfg %s, disastercfg %s, getcdninterval %d", v23Var.f412174n, v23Var.f412175o, Integer.valueOf(v23Var.f412173m));
        yp ypVar = v23Var.f412174n;
        if (ypVar != null && v23Var.f412175o != null) {
            CdnLogic.setCdnInfoParams(K(ypVar), K(v23Var.f412175o), v23Var.f412173m);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetCDNDns", "getcdndns ipv6 %d, codec1limit %d", Integer.valueOf(v23Var.f412176p), Integer.valueOf(v23Var.f412179s));
        CdnLogic.setUseIPv6Cdn(v23Var.f412176p == 1);
        if (v23Var.f412179s == 0) {
            ql3.f.INSTANCE.t(546L, 20L, 1L);
        } else {
            ql3.f.INSTANCE.t(546L, 21L, 1L);
        }
        h1 h1VarKa = c3.Ka();
        int i27 = v23Var.f412179s;
        synchronized (h1VarKa.f264946o) {
            h1VarKa.f264947p = i27;
            h1VarKa.f264948q.x("MicroMsg.CdnTransportEngine", i27);
        }
        this.f265004e.onSceneEnd(i17, i18, str, this);
    }
}
