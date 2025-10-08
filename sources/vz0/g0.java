package vz0;

import android.os.Bundle;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class g0 implements com.tencent.mm.ui.mmfb.sdk.c {

    /* renamed from: a */
    public final /* synthetic */ i0 f387240a;

    public g0(i0 i0Var) {
        this.f387240a = i0Var;
    }

    public void a(String str, Object obj) {
        i0 i0Var = this.f387240a;
        if (str == null || str.length() == 0) {
            m2.e("MicroMsg.RefreshTokenRunner", "response is null or nil", null);
            i0.a(i0Var, 1, "response is null or nil");
            return;
        }
        if (str.contains("access_token") && str.length() > 12) {
            try {
                JSONObject jSONObjectC = com.tencent.mm.ui.mmfb.sdk.o.c(str);
                if (jSONObjectC.has("access_token")) {
                    Bundle bundleB = i0.b(jSONObjectC);
                    i0Var.getClass();
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 2;
                    messageObtain.setData(bundleB);
                    i0Var.f387245c.sendMessage(messageObtain);
                    return;
                }
            } catch (Throwable th6) {
                m2.n("MicroMsg.RefreshTokenRunner", th6, "", new Object[0]);
            }
            i0.a(i0Var, 2, "decodeUrl fail");
            return;
        }
        try {
            com.tencent.mm.ui.mmfb.sdk.o.c(str);
        } catch (com.tencent.mm.ui.mmfb.sdk.n e16) {
            String str2 = "errCode = " + e16.f196078d + ", errType = " + e16.f196079e + ", errMsg = " + e16.getMessage();
            m2.e("MicroMsg.RefreshTokenRunner", "parseJson facebookerror, " + str2, null);
            m2.n("MicroMsg.RefreshTokenRunner", e16, "", new Object[0]);
            i0.a(i0Var, 3, str2);
            return;
        } catch (Exception e17) {
            m2.e("MicroMsg.RefreshTokenRunner", "parseJson exception : " + e17.getMessage(), null);
            m2.n("MicroMsg.RefreshTokenRunner", e17, "", new Object[0]);
        }
        i0.a(i0Var, 2, "parseJson error");
    }
}
