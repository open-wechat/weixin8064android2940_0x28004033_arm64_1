package jb;

import android.text.TextUtils;
import com.tencent.midas.api.request.APMidasDirectRequest;
import ib.e;
import ib.h;

/* loaded from: classes14.dex */
public class d extends e {
    public d(APMidasDirectRequest aPMidasDirectRequest) {
        String str;
        String str2;
        if (TextUtils.isEmpty(aPMidasDirectRequest.reportDomain) || TextUtils.isEmpty(aPMidasDirectRequest.reportSuffix)) {
            str = "wechat-channels.logdata.qq.com";
            str2 = "/v1/r/report/log_data";
        } else {
            str = aPMidasDirectRequest.reportDomain;
            str2 = aPMidasDirectRequest.reportSuffix;
        }
        ib.b bVar = this.f269047d;
        bVar.f269046j = 1;
        bVar.f269039c = str;
        bVar.f269041e = str2;
        bVar.f269044h = bVar.f269037a + h.a(str, "") + bVar.f269041e;
    }
}
