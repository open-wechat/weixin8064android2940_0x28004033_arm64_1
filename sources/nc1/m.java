package nc1;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.phonenumber.PhoneItem;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import org.json.JSONException;
import wq4.f46;

/* loaded from: classes8.dex */
public class m implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f309843a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f309844b;

    public m(n nVar, String str) {
        this.f309844b = nVar;
        this.f309843a = str;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(final int i16, final int i17, final String str, final com.tencent.mm.modelbase.o oVar) {
        AppBrandIDCardUI appBrandIDCardUI = this.f309844b.f309851a.f309813a;
        final String str2 = this.f309843a;
        appBrandIDCardUI.runOnUiThread(new Runnable() { // from class: nc1.m$$a
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                com.tencent.mm.protobuf.f fVar;
                PhoneItem phoneItem;
                m mVar = this.f309845d;
                int i18 = i16;
                int i19 = i17;
                com.tencent.mm.modelbase.o oVar2 = oVar;
                String str3 = str;
                String str4 = str2;
                r3 r3Var = mVar.f309844b.f309851a.f309813a.A;
                if (r3Var != null && r3Var.isShowing()) {
                    mVar.f309844b.f309851a.f309813a.A.dismiss();
                }
                if (i18 != 0 || i19 != 0 || (fVar = oVar2.f66621b.f66604a) == null) {
                    m2.e("MicroMsg.AppBrandIDCardUI", "SubmitAuthorizeUserID cgi failed, errType = %d, errCode = %d, errMsg = %s, rr.resp = %s", Integer.valueOf(i18), Integer.valueOf(i19), str3, oVar2.f66621b.f66604a);
                    return;
                }
                f46 f46Var = (f46) fVar;
                if (f46Var.f398769d == null) {
                    m2.e("MicroMsg.AppBrandIDCardUI", "ShowAuthorizeUserIDResp.auth_base_response is err", null);
                    AppBrandIDCardUI appBrandIDCardUI2 = mVar.f309844b.f309851a.f309813a;
                    co.a.makeText(appBrandIDCardUI2, appBrandIDCardUI2.getString(R.string.f46132mj), 0).show();
                    return;
                }
                m2.j("MicroMsg.AppBrandIDCardUI", "resp.auth_status:%d", Integer.valueOf(f46Var.f398770e));
                int i26 = f46Var.f398770e;
                if (i26 != 0) {
                    if (i26 != 1) {
                        return;
                    }
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14943, mVar.f309844b.f309851a.f309813a.f84306f, 5, mVar.f309844b.f309851a.f309813a.f84313p.f415499s);
                    AppBrandIDCardUI appBrandIDCardUI3 = mVar.f309844b.f309851a.f309813a;
                    appBrandIDCardUI3.f84317t = str4;
                    appBrandIDCardUI3.f84314q = f46Var.f398771f;
                    m2.j("MicroMsg.AppBrandIDCardUI", "switchToVerifyFragment", null);
                    ((rd5.t0) rd5.t0.f344539d).B(new h0(appBrandIDCardUI3));
                    return;
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14943, mVar.f309844b.f309851a.f309813a.f84306f, 9, mVar.f309844b.f309851a.f309813a.f84313p.f415499s);
                AppBrandIDCardUI appBrandIDCardUI4 = mVar.f309844b.f309851a.f309813a;
                int i27 = appBrandIDCardUI4.f84320w;
                if ((i27 == 1 || i27 == 2) && (phoneItem = appBrandIDCardUI4.B) != null) {
                    lb1.o0.f297233a.e(phoneItem);
                }
                Intent intent = new Intent();
                intent.putExtra("intent_err_code", f46Var.f398769d.f402239d);
                intent.putExtra("intent_auth_token", f46Var.f398772g);
                mVar.f309844b.f309851a.f309813a.setResult(-1, intent);
                mVar.f309844b.f309851a.f309813a.finish();
            }
        });
    }
}
