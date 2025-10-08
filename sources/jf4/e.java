package jf4;

import android.net.Uri;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;
import rg0.j1;
import wq4.a00;
import wq4.zz;

/* loaded from: classes10.dex */
public class e extends d1 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f279661d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f279662e;

    /* renamed from: f, reason: collision with root package name */
    public a00 f279663f;

    public e(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i16, String str8, int i17) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new zz();
        lVar.f66575b = new a00();
        lVar.f66576c = "/cgi-bin/mmpay-bin/checkuserauthjsapi";
        lVar.f66577d = 2728;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f279662e = oVarA;
        zz zzVar = (zz) oVarA.f66620a.f66594a;
        zzVar.f416482d = str;
        zzVar.f416484f = str2;
        zzVar.f416483e = str3;
        zzVar.f416485g = str4;
        zzVar.f416487i = str5;
        zzVar.f416486h = str6;
        zzVar.f416488m = str7;
        zzVar.f416489n = i16;
        zzVar.f416490o = rf4.g0.b();
        zzVar.f416493r = 1;
        zzVar.f416491p = null;
        zzVar.f416492q = null;
        zzVar.f416499x = str8;
        zzVar.f416498w = i17;
        cq2.a aVar = (cq2.a) ((fq2.a) j1.s(fq2.a.class));
        boolean zA = aVar.a();
        i14.v vVarA = i14.u.a();
        zzVar.f416494s = aVar.isRoot() ? 1 : 0;
        zzVar.f416495t = vVarA.f266270a;
        zzVar.f416496u = vVarA.f266271b;
        zzVar.f416497v = zA ? 1 : 0;
        m2.j("MicroMsg.NetSceneCheckUserAuthJsapi", "appId: %s, url: %s, jsapiScene: %s, isOpenTouchPay: %b", str, str7, Integer.valueOf(i16), Boolean.valueOf(zA));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f279661d = u0Var;
        return dispatch(sVar, this.f279662e, this);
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
            a00 a00Var = (a00) oVar.f66621b.f66604a;
            this.f279663f = a00Var;
            zz zzVar = (zz) oVar.f66620a.f66594a;
            String str3 = zzVar.f416488m;
            if (str3 != null) {
                String queryParameter = Uri.parse(str3).getQueryParameter("appid");
                if (queryParameter != zzVar.f416482d) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14954, this.f279663f.f394337h, "", Integer.valueOf(zzVar.f416489n), zzVar.f416499x, zzVar.f416482d, Integer.valueOf(zzVar.f416493r), Integer.valueOf(zzVar.f416498w), zzVar.f416488m, queryParameter);
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14954, this.f279663f.f394337h, "", Integer.valueOf(zzVar.f416489n), zzVar.f416499x, zzVar.f416482d, Integer.valueOf(zzVar.f416493r), Integer.valueOf(zzVar.f416498w), zzVar.f416488m);
                }
            } else if (zzVar.f416491p != null && zzVar.f416492q != null) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14954, a00Var.f394337h, "", Integer.valueOf(zzVar.f416489n), zzVar.f416499x, zzVar.f416482d, Integer.valueOf(zzVar.f416493r), Integer.valueOf(zzVar.f416498w), zzVar.f416492q, zzVar.f416491p);
            }
            m2.j("MicroMsg.NetSceneCheckUserAuthJsapi", "CheckUserAuthJsapiResponse resp.ErrCode is " + this.f279663f.f394333d + " resp.ErrMsg is " + this.f279663f.f394334e, null);
            str2 = this.f279663f.f394334e;
        } else {
            str2 = str;
        }
        this.f279661d.onSceneEnd(i17, i18, str2, this);
    }
}
