package cs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class f0 implements pp4.d {

    /* renamed from: a */
    public final /* synthetic */ g0 f205760a;

    public f0(g0 g0Var) {
        this.f205760a = g0Var;
    }

    @Override // pp4.d
    public final void a(boolean z16) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onInstallApkResult", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.InstallDownloadTask$doAction$1$1");
        g0 g0Var = this.f205760a;
        if (z16) {
            SnsMethodCalculate.markStartTimeMs("access$makeReturnOK", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.InstallDownloadTask");
            JSONObject jSONObjectL = g0Var.l();
            SnsMethodCalculate.markEndTimeMs("access$makeReturnOK", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.InstallDownloadTask");
            g0Var.b(jSONObjectL);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("SnsAdJs.InstallDownload", "install failed, check permission!!", null);
            g0Var.b(g0Var.g("install failed, check permission!!"));
        }
        SnsMethodCalculate.markEndTimeMs("onInstallApkResult", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.InstallDownloadTask$doAction$1$1");
    }
}
