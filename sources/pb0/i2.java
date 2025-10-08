package pb0;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tenpay.ndk.CertUtil;
import com.tenpay.ndk.WxSmCertUtil;

/* loaded from: classes10.dex */
public class i2 implements so4.a {
    @Override // so4.a
    public boolean a(Context context, String[] strArr, String str) {
        String str2 = strArr[0];
        str2.getClass();
        if (!str2.equals("//cleanpaycn")) {
            return false;
        }
        com.tencent.mm.wallet_core.model.j.b().getClass();
        boolean z16 = x8.f182599a;
        c4.b(true);
        CertUtil.getInstance().clearAllCert();
        WxSmCertUtil.getInstance().clearAllCert();
        return true;
    }
}
