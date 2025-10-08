package vx3;

import android.content.Context;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w4;
import iw1.d0;
import iw1.e0;
import org.json.JSONObject;
import wq4.m2;
import wq4.n2;
import wq4.o2;

/* loaded from: classes4.dex */
public class i extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final o f387130d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f387131e;

    /* renamed from: f, reason: collision with root package name */
    public final String f387132f;

    public i(String str, String str2) {
        String strOptString;
        String strD;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new n2();
        lVar.f66575b = new o2();
        lVar.f66576c = "/cgi-bin/mmoc-bin/ad/adchannelmsg";
        lVar.f66577d = 2538;
        o oVarA = lVar.a();
        this.f387130d = oVarA;
        n2 n2Var = (n2) oVarA.f66620a.f66594a;
        m2 m2Var = new m2();
        int i16 = 2;
        m2Var.f404602h = 2;
        SnsMethodCalculate.markStartTimeMs("getNetWorkType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdLadingPageClick");
        Context context = a3.f181960a;
        if (w4.y(context)) {
            i16 = 1;
        } else if (!w4.o(context)) {
            i16 = w4.p(context) ? 3 : w4.q(context) ? 4 : w4.r(context) ? 5 : 0;
        }
        SnsMethodCalculate.markEndTimeMs("getNetWorkType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdLadingPageClick");
        m2Var.f404599e = i16;
        m2Var.f404604m = xq3.b.d();
        xq3.b.c();
        m2Var.f404605n = "";
        m2Var.f404609r = xq3.b.a();
        m2Var.f404608q = xq3.b.e();
        PString pString = new PString();
        SnsMethodCalculate.markStartTimeMs("getWaid", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdLadingPageClick");
        if (str2.contains("uxinfo")) {
            try {
                strOptString = new JSONObject(str2).optString("uxinfo");
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("NetSceneAdLadingPageClick", "getWaid exop=" + th6.toString(), null);
            }
            if (TextUtils.isEmpty(strOptString)) {
                SnsMethodCalculate.markEndTimeMs("getWaid", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdLadingPageClick");
                strD = "";
            } else {
                String waidPkgByUxInfo = ADInfo.getWaidPkgByUxInfo(strOptString);
                if (!TextUtils.isEmpty(waidPkgByUxInfo)) {
                    pString.value = waidPkgByUxInfo;
                    strD = d14.c.d(waidPkgByUxInfo);
                    SnsMethodCalculate.markEndTimeMs("getWaid", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdLadingPageClick");
                }
                SnsMethodCalculate.markEndTimeMs("getWaid", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdLadingPageClick");
                strD = "";
            }
        } else {
            SnsMethodCalculate.markEndTimeMs("getWaid", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdLadingPageClick");
            strD = "";
        }
        m2Var.f404610s = strD;
        String str3 = pString.value;
        m2Var.f404611t = str3 != null ? str3 : "";
        n2Var.f405321e = m2Var;
        n2Var.f405320d = str;
        n2Var.f405322f = str2;
        this.f387132f = str;
        try {
            com.tencent.mm.sdk.platformtools.m2.j("NetSceneAdLadingPageClick", "build req, channel=" + str, null);
            g0 g0Var = g0.INSTANCE;
            g0Var.y(1612, 90);
            if (K()) {
                fs3.a.f233164a.a(str, m2Var, str2);
            }
            if (TextUtils.isEmpty(str) || !str.equals(String.valueOf(13387))) {
                return;
            }
            g0Var.y(1914, 3);
        } catch (Throwable th7) {
            com.tencent.mm.sdk.platformtools.m2.e("NetSceneAdLadingPageClick", "adTecReport exp=" + th7.toString(), null);
        }
    }

    public static boolean K() {
        SnsMethodCalculate.markStartTimeMs("isReport2Kv", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdLadingPageClick");
        try {
            boolean z16 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_ad_adchannel_to_kv, 0) > 0;
            SnsMethodCalculate.markEndTimeMs("isReport2Kv", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdLadingPageClick");
            return z16;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("NetSceneAdLadingPageClick", "isReport2Kv, exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("isReport2Kv", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdLadingPageClick");
            return false;
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdLadingPageClick");
        com.tencent.mm.sdk.platformtools.m2.j("NetSceneAdLadingPageClick", "doScene, channel=" + this.f387132f, null);
        this.f387131e = u0Var;
        int iDispatch = dispatch(sVar, this.f387130d, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdLadingPageClick");
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdLadingPageClick");
        int i16 = this.f387130d.f66623d;
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdLadingPageClick");
        return i16;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdLadingPageClick");
        com.tencent.mm.sdk.platformtools.m2.j("NetSceneAdLadingPageClick", "errType=" + i17 + ", errCode=" + i18 + ", errMsg=" + str + ", channel=" + this.f387132f, null);
        if (i17 != 0 || i18 != 0) {
            g0.INSTANCE.y(1612, 91);
        }
        u0 u0Var = this.f387131e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdLadingPageClick");
    }
}
