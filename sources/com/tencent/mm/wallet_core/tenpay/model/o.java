package com.tencent.mm.wallet_core.tenpay.model;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.e1;
import com.tencent.mm.wallet_core.model.p1;
import com.tencent.mm.wallet_core.model.z0;
import com.tenpay.android.wechat.TenpayUtil;
import java.nio.charset.StandardCharsets;
import java.util.Vector;
import mq4.v;
import nt0.w1;
import org.json.JSONObject;
import wq4.nh5;
import wq4.x76;
import wq4.y76;

/* loaded from: classes10.dex */
public abstract class o extends z0 {
    public static final boolean IS_SPLIT_CGI = true;
    public static final String TAG = "MicroMsg.NetSenceTenPayBase";
    public static Vector<String> cgiFunNameVector = new Vector<>();
    protected boolean isFake = false;

    static {
        int i16 = 0;
        while (true) {
            String[] strArr = v.f306283b;
            if (i16 >= strArr.length) {
                return;
            }
            cgiFunNameVector.add(strArr[i16]);
            i16++;
        }
    }

    public boolean canRetry() {
        return true;
    }

    public void certSignConfig() {
        if (cgiFunNameVector.contains(this.f200683rr.f66622c)) {
            return;
        }
        m2.j(TAG, "cert try get errormsg %s", Integer.valueOf(com.tencent.mm.wallet_core.model.j.b().c()));
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.wallet_core.model.j.b().e(a3.f181960a);
        x76 x76Var = (x76) this.f200683rr.f66620a.f66594a;
        nh5 nh5Var = x76Var.f414078f;
        String str = nh5Var != null ? new String(nh5Var.f405660f.f181696a) : "";
        nh5 nh5Var2 = x76Var.f414079g;
        String str2 = new String((str + "&&" + (nh5Var2 != null ? new String(nh5Var2.f405660f.f181696a) : "")).getBytes());
        p1.c().getClass();
        String strB = p1.b();
        if (com.tencent.mm.wallet_core.model.j.b().f(strB)) {
            g0 g0Var = g0.INSTANCE;
            g0Var.idkeyStat(414L, 20L, 1L, true);
            com.tencent.mm.wallet_core.model.j jVarB = com.tencent.mm.wallet_core.model.j.b();
            jVarB.getClass();
            String strA = jVarB.a(strB, str2.getBytes(StandardCharsets.UTF_8));
            if (x8.K0(strA)) {
                g0Var.c(20743, "user_identification", "pay_cert_sign", "", "", "", "", Integer.valueOf(com.tencent.mm.wallet_core.model.j.b().c()));
            }
            g0Var.idkeyStat(414L, 21L, System.currentTimeMillis() - jCurrentTimeMillis, true);
            x76Var.f414080h = strA;
            x76Var.f414081i = strB;
        } else {
            m2.j(TAG, "cert not exist cn %s %s", strB, Integer.valueOf(com.tencent.mm.wallet_core.model.j.b().c()));
        }
        m2.j(TAG, "sign cost time %s cn %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), strB);
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void configRequest(boolean z16, boolean z17) {
        com.tencent.mm.modelbase.o commReqResp = getCommReqResp();
        if (commReqResp == null) {
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66574a = new x76();
            lVar.f66575b = new y76();
            String uri = getUri();
            int funcId = getFuncId();
            lVar.f66576c = uri;
            lVar.f66577d = funcId;
            lVar.f66578e = 185;
            lVar.f66579f = 1000000185;
            commReqResp = lVar.a();
            commReqResp.setIsUserCmd(!canRetry());
        }
        x76 x76Var = (x76) commReqResp.f66620a.f66594a;
        if (z16) {
            x76Var.f414076d = getTenpayCgicmd();
        }
        if (z17) {
            x76Var.f414077e = 1;
        }
        setCommReqResp(commReqResp);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        int iDoSceneSimulately;
        this.callback = u0Var;
        certSignConfig();
        if (this.isFake && (iDoSceneSimulately = doSceneSimulately(this.f200683rr, sVar, u0Var)) != -1) {
            return iDoSceneSimulately;
        }
        if (!w1.J()) {
            return dispatch(sVar, this.f200683rr, this);
        }
        m2.e(TAG, "hy: serious error: is payupay", null);
        u0Var.onSceneEnd(1000, -100868, "Pay Method Err", this);
        return 1;
    }

    public int doSceneSimulately(com.tencent.mm.modelbase.o oVar, s sVar, u0 u0Var) {
        x76 x76Var = (x76) oVar.f66620a.f66594a;
        nh5 nh5Var = x76Var.f414078f;
        if (nh5Var != null) {
            new String(nh5Var.f405660f.f181696a);
        }
        nh5 nh5Var2 = x76Var.f414079g;
        if (nh5Var2 != null) {
            new String(nh5Var2.f405660f.f181696a);
        }
        getPayCgicmd();
        if (!this.isFake) {
            return -1;
        }
        y76 y76Var = (y76) oVar.f66621b.f66604a;
        if (y76Var == null) {
            y76Var = new y76();
        }
        byte[] bytes = "".getBytes();
        nh5 nh5Var3 = new nh5();
        nh5Var3.d(bytes);
        y76Var.f414982d = nh5Var3;
        y76Var.f414985g = getPayCgicmd();
        y76Var.f414983e = 0;
        try {
            JSONObject jSONObject = new JSONObject((String) null);
            y76Var.f414986h = jSONObject.optInt("TenpayErrType");
            y76Var.f414987i = jSONObject.optString("TenpayErrMsg");
        } catch (Exception e16) {
            m2.n(TAG, e16, "", new Object[0]);
        }
        onGYNetEnd(1, 0, 0, "", oVar, null);
        return 1;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public String getEncryptUrl(String str) {
        return TenpayUtil.signWith3Des(str);
    }

    public int getFuncId() {
        return 385;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public int getPayCgicmd() {
        return getTenpayCgicmd();
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public e1 getRetModel(com.tencent.mm.modelbase.o oVar) {
        y76 y76Var = (y76) oVar.f66621b.f66604a;
        e1 e1Var = new e1();
        int i16 = y76Var.f414985g;
        e1Var.f200533c = y76Var.f414984f;
        e1Var.f200532b = y76Var.f414983e;
        e1Var.f200531a = y76Var.f414982d;
        e1Var.f200535e = y76Var.f414987i;
        e1Var.f200534d = y76Var.f414986h;
        return e1Var;
    }

    public abstract int getTenpayCgicmd();

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 385;
    }

    public String getUri() {
        return "/cgi-bin/micromsg-bin/tenpay";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void putToReqText(com.tencent.mm.modelbase.o oVar, nh5 nh5Var) {
        ((x76) oVar.f66620a.f66594a).f414078f = nh5Var;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void putToWXReqText(com.tencent.mm.modelbase.o oVar, nh5 nh5Var) {
        ((x76) oVar.f66620a.f66594a).f414079g = nh5Var;
    }

    public void setFake() {
        this.isFake = true;
    }
}
