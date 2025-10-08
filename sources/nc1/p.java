package nc1;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.phonenumber.PhoneItem;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import wq4.jb;
import wq4.wk6;

/* loaded from: classes8.dex */
public class p implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f309860a;

    public p(c0 c0Var) {
        this.f309860a = c0Var;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(final int i16, final int i17, final String str, final com.tencent.mm.modelbase.o oVar) {
        this.f309860a.f309813a.runOnUiThread(new Runnable() { // from class: nc1.p$$a
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                com.tencent.mm.protobuf.f fVar;
                PhoneItem phoneItem;
                c0 c0Var = this.f309861d.f309860a;
                int i18 = i16;
                int i19 = i17;
                com.tencent.mm.modelbase.o oVar2 = oVar;
                if (i18 != 0 || i19 != 0 || (fVar = oVar2.f66621b.f66604a) == null) {
                    m2.e("MicroMsg.AppBrandIDCardUI", "SubmitAuthorizeUserID cgi failed, errType = %d, errCode = %d, errMsg = %s, rr.resp = %s", Integer.valueOf(i18), Integer.valueOf(i19), str, oVar2.f66621b.f66604a);
                    AppBrandIDCardUI appBrandIDCardUI = c0Var.f309813a;
                    co.a.makeText(appBrandIDCardUI, appBrandIDCardUI.getString(R.string.f46132mj), 0).show();
                    return;
                }
                wk6 wk6Var = (wk6) fVar;
                jb jbVar = wk6Var.f413516d;
                if (jbVar == null) {
                    m2.e("MicroMsg.AppBrandIDCardUI", "VerifySmsCodeResp.auth_base_response is null", null);
                    return;
                }
                Object[] objArr = new Object[2];
                objArr[0] = Integer.valueOf(jbVar.f402239d);
                String str2 = wk6Var.f413516d.f402240e;
                boolean z16 = x8.f182599a;
                if (str2 == null) {
                    str2 = "";
                }
                objArr[1] = str2;
                m2.j("MicroMsg.AppBrandIDCardUI", "VerifySmsCodeResp.auth_base_response errcode:%s, errMsg:%s", objArr);
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                String str3 = c0Var.f309813a.f84306f;
                AppBrandIDCardUI appBrandIDCardUI2 = c0Var.f309813a;
                g0Var.c(14943, str3, 8, appBrandIDCardUI2.f84313p.f415499s);
                int i26 = wk6Var.f413516d.f402239d;
                if (i26 != 0) {
                    if (i26 == 40013) {
                        c0.a(c0Var, appBrandIDCardUI2.getString(R.string.f46137mo));
                        return;
                    } else {
                        c0.a(c0Var, appBrandIDCardUI2.getString(R.string.f46136mn));
                        return;
                    }
                }
                g0Var.c(14943, appBrandIDCardUI2.f84306f, 9, appBrandIDCardUI2.f84313p.f415499s);
                m2.j("MicroMsg.AppBrandIDCardUI", "verify success", null);
                int i27 = appBrandIDCardUI2.f84320w;
                if ((i27 == 1 || i27 == 2) && (phoneItem = appBrandIDCardUI2.B) != null) {
                    lb1.o0.f297233a.e(phoneItem);
                }
                Intent intent = new Intent();
                intent.putExtra("intent_err_code", wk6Var.f413516d.f402239d);
                intent.putExtra("intent_auth_token", wk6Var.f413517e);
                appBrandIDCardUI2.setResult(-1, intent);
                appBrandIDCardUI2.finish();
            }
        });
    }
}
