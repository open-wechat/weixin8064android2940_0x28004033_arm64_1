package jf4;

import android.net.Uri;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;
import com.tencent.mm.wallet_core.model.i1;
import wq4.cz;
import wq4.dz;

/* loaded from: classes10.dex */
public class d extends d1 {

    /* renamed from: d */
    public u0 f279657d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f279658e;

    public d(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i16, String str8, int i17) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new cz();
        lVar.f66575b = new dz();
        lVar.f66576c = "/cgi-bin/mmpay-bin/checkpayjsapi";
        lVar.f66577d = 580;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f279658e = oVarA;
        cz czVar = (cz) oVarA.f66620a.f66594a;
        czVar.f396889d = str;
        czVar.f396891f = str2;
        czVar.f396890e = str3;
        czVar.f396892g = str4;
        czVar.f396894i = str5;
        czVar.f396893h = str6;
        czVar.f396895m = str7;
        czVar.f396896n = i16;
        czVar.f396897o = rf4.g0.b();
        if (i1.f200557a) {
            czVar.f396898p = i1.f200559c;
        }
        czVar.f396901s = 1;
        czVar.f396903u = str8;
        czVar.f396902t = i17;
        m2.j("MicroMsg.NetSceneCheckPayJsapi", "appId: %s, url: %s, jsapiScene: %s", str, str7, Integer.valueOf(i16));
    }

    public String K() {
        return ((dz) this.f279658e.f66621b.f66604a).f397779h;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f279657d = u0Var;
        return dispatch(sVar, this.f279658e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 580;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        String str2;
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.modelbase.o oVar = (com.tencent.mm.modelbase.o) v0Var;
            dz dzVar = (dz) oVar.f66621b.f66604a;
            m2.j("MicroMsg.NetSceneCheckPayJsapi", "NetSceneCheckPayJsapi resp.ErrCode is " + dzVar.f397775d + " resp.ErrMsg is " + dzVar.f397776e, null);
            cz czVar = (cz) oVar.f66620a.f66594a;
            String str3 = czVar.f396895m;
            if (str3 != null) {
                String queryParameter = Uri.parse(str3).getQueryParameter("appid");
                if (queryParameter != czVar.f396889d) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14954, dzVar.f397779h, "", Integer.valueOf(czVar.f396896n), czVar.f396903u, czVar.f396889d, Integer.valueOf(czVar.f396901s), Integer.valueOf(czVar.f396902t), czVar.f396895m, queryParameter);
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14954, dzVar.f397779h, "", Integer.valueOf(czVar.f396896n), czVar.f396903u, czVar.f396889d, Integer.valueOf(czVar.f396901s), Integer.valueOf(czVar.f396902t), czVar.f396895m);
                }
            } else if (czVar.f396899q != null && czVar.f396900r != null) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14954, dzVar.f397779h, "", Integer.valueOf(czVar.f396896n), czVar.f396903u, czVar.f396889d, Integer.valueOf(czVar.f396901s), Integer.valueOf(czVar.f396902t), czVar.f396900r, czVar.f396899q);
            }
            m2.j("MicroMsg.NetSceneCheckPayJsapi", "NetSceneCheckPayJsapi resp.ErrCode is " + dzVar.f397775d + " resp.ErrMsg is " + dzVar.f397776e, null);
            str2 = dzVar.f397776e;
        } else {
            str2 = str;
        }
        this.f279657d.onSceneEnd(i17, i18, str2, this);
    }

    public d(String str, String str2, String str3, String str4, String str5, String str6, int i16, String str7, String str8, String str9, int i17) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new cz();
        lVar.f66575b = new dz();
        lVar.f66576c = "/cgi-bin/mmpay-bin/checkpayjsapi";
        lVar.f66577d = 580;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f279658e = oVarA;
        cz czVar = (cz) oVarA.f66620a.f66594a;
        czVar.f396889d = str;
        czVar.f396891f = str2;
        czVar.f396890e = str3;
        czVar.f396892g = str4;
        czVar.f396894i = str5;
        czVar.f396893h = str6;
        czVar.f396896n = i16;
        czVar.f396899q = str7;
        czVar.f396900r = str8;
        czVar.f396901s = 2;
        czVar.f396903u = str9;
        czVar.f396902t = i17;
        czVar.f396897o = rf4.g0.b();
        if (i1.f200557a) {
            czVar.f396898p = i1.f200559c;
        }
        m2.j("MicroMsg.NetSceneCheckPayJsapi", "appId: %s, UserName: %s, path: %s", str, str7, str8);
    }
}
