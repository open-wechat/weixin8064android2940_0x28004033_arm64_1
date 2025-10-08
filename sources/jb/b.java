package jb;

import android.text.TextUtils;
import com.tencent.midas.api.APMidasPayAPI;
import com.tencent.midas.comm.APIPConfig;
import com.tencent.midas.control.APMidasPayHelper;
import com.tencent.midas.data.APPluginDataInterface;
import ib.e;
import ib.h;

/* loaded from: classes14.dex */
public class b extends e {
    public b() {
        String offerId = APPluginDataInterface.singleton().getOfferId();
        if (TextUtils.isEmpty(offerId)) {
            return;
        }
        String str = String.format("/cgi-bin/log_data.fcg?offer_id=%s", offerId);
        String str2 = String.format("/cgi-bin/log_data.fcg?offer_id=%s", offerId);
        String str3 = String.format("/cgi-bin/log_data.fcg?offer_id=%s", offerId);
        ib.b bVar = this.f269047d;
        bVar.getClass();
        String str4 = APMidasPayAPI.env;
        if (APMidasPayHelper.isPayCenterSDK) {
            bVar.f269040d = APIPConfig.getDomain(str4);
            bVar.f269041e = str3;
        } else if (str4.equals(APMidasPayAPI.ENV_DEV)) {
            bVar.f269040d = "dev.api.unipay.qq.com";
            bVar.f269041e = str;
        } else if (str4.equals("test")) {
            bVar.f269040d = "sandbox.api.unipay.qq.com";
            bVar.f269041e = str2;
        } else if (str4.equals("release") || str4.equals(APMidasPayAPI.ENV_TESTING)) {
            bVar.f269040d = "szmg.qq.com";
            bVar.f269041e = str3;
        }
        bVar.f269046j = 1;
        bVar.f269039c = bVar.f269040d;
        if (str4.equals(APMidasPayAPI.ENV_DEV)) {
            bVar.f269044h = bVar.f269037a + h.a(bVar.f269040d, "") + bVar.f269041e;
            return;
        }
        if (str4.equals("test")) {
            bVar.f269044h = bVar.f269037a + h.a(bVar.f269040d, "") + bVar.f269041e;
            return;
        }
        if (str4.equals("release")) {
            bVar.f269044h = bVar.f269037a + h.a(bVar.f269040d, "") + bVar.f269041e;
            return;
        }
        if (str4.equals(APMidasPayAPI.ENV_TESTING)) {
            bVar.f269044h = bVar.f269037a + h.a(bVar.f269040d, "") + bVar.f269041e;
        }
    }
}
