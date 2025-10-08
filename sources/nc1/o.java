package nc1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardUI;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.dn5;
import wq4.jb;

/* loaded from: classes8.dex */
public class o implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f309853a;

    public o(c0 c0Var) {
        this.f309853a = c0Var;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(final int i16, final int i17, final String str, final com.tencent.mm.modelbase.o oVar) {
        this.f309853a.f309813a.runOnUiThread(new Runnable() { // from class: nc1.o$$a
            @Override // java.lang.Runnable
            public final void run() {
                com.tencent.mm.protobuf.f fVar;
                c0 c0Var = this.f309854d.f309853a;
                int i18 = i16;
                int i19 = i17;
                com.tencent.mm.modelbase.o oVar2 = oVar;
                if (i18 != 0 || i19 != 0 || (fVar = oVar2.f66621b.f66604a) == null) {
                    m2.e("MicroMsg.AppBrandIDCardUI", "sendSms cgi failed, errType = %d, errCode = %d, errMsg = %s, rr.resp = %s", Integer.valueOf(i18), Integer.valueOf(i19), str, oVar2.f66621b.f66604a);
                    AppBrandIDCardUI appBrandIDCardUI = c0Var.f309813a;
                    co.a.makeText(appBrandIDCardUI, appBrandIDCardUI.getString(R.string.f46132mj), 0).show();
                    return;
                }
                dn5 dn5Var = (dn5) fVar;
                jb jbVar = dn5Var.f397459d;
                if (jbVar == null) {
                    m2.j("MicroMsg.AppBrandIDCardUI", "SendSmsResp.auth_base_response is null", null);
                    c0.a(c0Var, c0Var.f309813a.getString(R.string.f46138mp));
                    return;
                }
                m2.j("MicroMsg.AppBrandIDCardUI", "SendSmsResp.auth_base_response.err_code:%d", Integer.valueOf(jbVar.f402239d));
                if (dn5Var.f397459d.f402239d != 0) {
                    c0.a(c0Var, c0Var.f309813a.getString(R.string.f46138mp));
                    return;
                }
                AppBrandIDCardUI appBrandIDCardUI2 = c0Var.f309813a;
                String str2 = dn5Var.f397460e;
                appBrandIDCardUI2.f84318u = str2;
                m2.j("MicroMsg.AppBrandIDCardUI", "send success, verifyToken:%s", str2);
            }
        });
    }
}
