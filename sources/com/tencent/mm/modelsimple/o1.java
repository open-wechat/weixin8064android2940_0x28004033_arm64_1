package com.tencent.mm.modelsimple;

import com.google.android.gms.wearable.WearableStatusCodes;
import com.tencent.mm.sdk.platformtools.MultiProcessSharedPreferences;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import wq4.f47;
import wq4.g47;

/* loaded from: classes4.dex */
public class o1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f67246d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f67247e;

    /* renamed from: f, reason: collision with root package name */
    public int f67248f = 3;

    public o1(String str, int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new f47();
        lVar.f66575b = new g47();
        lVar.f66576c = "/cgi-bin/micromsg-bin/yybgetpkgsig";
        lVar.f66577d = 729;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f67246d = oVarA;
        f47 f47Var = (f47) oVarA.f66620a.f66594a;
        f47Var.f398773d = k2.d();
        f47Var.f398774e = xc3.r.INSTANCE.d3(0);
        f47Var.f398775f = str;
        f47Var.f398776g = i16;
        m2.j("MicroMsg.NetSceneYybGetPkgSig", "summertoken YybGetPkgSig Language[%s], PkgName[%s], versionCode[%d], stack[%s]", f47Var.f398773d, str, Integer.valueOf(i16), new c4());
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f67247e = u0Var;
        return dispatch(sVar, this.f67246d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 729;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.modelbase.o oVar = this.f67246d;
        f47 f47Var = (f47) oVar.f66620a.f66594a;
        g47 g47Var = (g47) oVar.f66621b.f66604a;
        m2.j("MicroMsg.NetSceneYybGetPkgSig", "summertoken YybGetPkgSig onGYNetEnd netId[%d], errType[%d], errCode[%d], errMsg[%s], ret[%d], sig[%s]", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str, Integer.valueOf(g47Var.f399621d), g47Var.f399622e);
        if (i17 != 0 || i18 != 0) {
            m2.s("MicroMsg.NetSceneYybGetPkgSig", "summertoken YybGetPkgSig err and return!", null);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(322L, 1L, 1L, false);
            g0Var.c(11098, 4001, String.format("%s,%d,%d,%d", f47Var.f398775f, Integer.valueOf(f47Var.f398776g), Integer.valueOf(i17), Integer.valueOf(i18)));
            this.f67247e.onSceneEnd(i17, i18, str, this);
            return;
        }
        int i19 = g47Var.f399621d;
        if (i19 == 2 || i19 == 3) {
            int i26 = this.f67248f - 1;
            this.f67248f = i26;
            if (i26 <= 0) {
                m2.s("MicroMsg.NetSceneYybGetPkgSig", "summertoken err and return with no try!", null);
                com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var2.idkeyStat(322L, 2L, 1L, false);
                g0Var2.c(11098, 4002, String.format("%s,%d", f47Var.f398775f, Integer.valueOf(f47Var.f398776g)));
                this.f67247e.onSceneEnd(3, -1, "", this);
                return;
            }
            m2.j("MicroMsg.NetSceneYybGetPkgSig", "summertoken do scene again retryCount:%d", Integer.valueOf(i26));
            doScene(dispatcher(), this.f67247e);
        } else if (i19 == 1) {
            r4 r4Var = (r4) MultiProcessSharedPreferences.b(a3.f181960a, "yyb_pkg_sig_prefs", 4);
            r4Var.getClass();
            r4Var.remove(f47Var.f398775f);
            com.tencent.mm.plugin.report.service.g0 g0Var3 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var3.idkeyStat(322L, 5L, 1L, false);
            g0Var3.c(11098, Integer.valueOf(WearableStatusCodes.ASSET_UNAVAILABLE), String.format("%s,%d", f47Var.f398775f, Integer.valueOf(f47Var.f398776g)));
            m2.j("MicroMsg.NetSceneYybGetPkgSig", "summertoken ret no sig[%s] and remove", g47Var.f399622e);
        } else if (i19 == 4) {
            m2.s("MicroMsg.NetSceneYybGetPkgSig", "summertoken ret no need try and revise", null);
            com.tencent.mm.plugin.report.service.g0 g0Var4 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var4.idkeyStat(322L, 4L, 1L, false);
            g0Var4.c(11098, Integer.valueOf(WearableStatusCodes.INVALID_TARGET_NODE), String.format("%s,%d", f47Var.f398775f, Integer.valueOf(f47Var.f398776g)));
        } else {
            m2.j("MicroMsg.NetSceneYybGetPkgSig", "summertoken ret sig[%s]", g47Var.f399622e);
            r4 r4Var2 = (r4) MultiProcessSharedPreferences.b(a3.f181960a, "yyb_pkg_sig_prefs", 4);
            r4Var2.getClass();
            r4Var2.putString(f47Var.f398775f, g47Var.f399622e).commit();
            com.tencent.mm.plugin.report.service.g0 g0Var5 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var5.idkeyStat(322L, 3L, 1L, false);
            g0Var5.c(11098, Integer.valueOf(WearableStatusCodes.DATA_ITEM_TOO_LARGE), String.format("%s,%d,%s", f47Var.f398775f, Integer.valueOf(f47Var.f398776g), g47Var.f399622e));
        }
        this.f67247e.onSceneEnd(i17, i18, str, this);
    }
}
