package h64;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import com.tenpay.android.wechat.PayuSecureEncrypt;
import e64.w1;

/* loaded from: classes8.dex */
public final class q0 extends s44.o0 {
    @Override // s44.o0
    public boolean d(Context context, Bundle bundle) {
        String strR = r();
        if (strR == null || wk5.n0.K(strR)) {
            return false;
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", strR);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        return true;
    }

    @Override // s44.o0
    public void e(e64.w wVar) {
        if (wVar == null) {
            return;
        }
        wVar.f219366i = r();
    }

    @Override // s44.o0
    public String g() {
        return "3";
    }

    @Override // s44.o0
    public boolean j() {
        return false;
    }

    @Override // s44.o0
    public void m(String str, e64.j0 j0Var) {
        super.m(str, j0Var);
    }

    @Override // s44.o0
    public void n() {
    }

    public final String r() {
        e64.j0 j0Var = this.f351847b;
        if (j0Var == null) {
            return "";
        }
        String str = j0Var.f219189d;
        boolean z16 = true;
        if (!(kotlin.jvm.internal.o.b(str, "3") ? true : kotlin.jvm.internal.o.b(str, PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT))) {
            return "";
        }
        String str2 = j0Var.f219191f;
        try {
            String str3 = j0Var.f219192g;
            if (str3 == null || wk5.n0.K(str3)) {
                return str2;
            }
            byte[] bArrDecode = Base64.decode(j0Var.f219192g, 0);
            w1 w1Var = new w1();
            w1Var.parseFrom(bArrDecode);
            String str4 = w1Var.f219371d;
            if (str4 != null) {
                if (!wk5.n0.K(str4)) {
                    z16 = false;
                }
            }
            return !z16 ? str4 : str2;
        } catch (Throwable th6) {
            m2.n("H5StatusService", th6, "parse jump err", new Object[0]);
            return str2;
        }
    }
}
