package nr3;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static long f313713a;

    public static void a(Context context, String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("checkWriteGiftCodeAndShowTip", "com.tencent.mm.plugin.sns.ad.helper.AdClipboardHelper");
        if (!TextUtils.isEmpty(str)) {
            c(str);
            if (!TextUtils.isEmpty(str2)) {
                long j16 = f313713a;
                boolean z16 = x8.f182599a;
                if (System.currentTimeMillis() - j16 > 1500) {
                    f313713a = System.currentTimeMillis();
                    com.tencent.mm.sdk.platformtools.x3.i(new j(context, str2), 800L);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkWriteGiftCodeAndShowTip", "com.tencent.mm.plugin.sns.ad.helper.AdClipboardHelper");
    }

    public static void b(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("writeDelayDeepLink", "com.tencent.mm.plugin.sns.ad.helper.AdClipboardHelper");
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            SnsMethodCalculate.markEndTimeMs("writeDelayDeepLink", "com.tencent.mm.plugin.sns.ad.helper.AdClipboardHelper");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("wx_ad_pkgname", str);
            jSONObject.put("wx_ad_deeplink", str2);
            com.tencent.mm.sdk.platformtools.b0.d(com.tencent.mm.sdk.platformtools.a3.f181960a, "wx_ad_deeplink", jSONObject.toString(), null);
        } catch (Throwable th6) {
            th6.toString();
        }
        SnsMethodCalculate.markEndTimeMs("writeDelayDeepLink", "com.tencent.mm.plugin.sns.ad.helper.AdClipboardHelper");
    }

    public static void c(String str) {
        SnsMethodCalculate.markStartTimeMs("writeGiftCode", "com.tencent.mm.plugin.sns.ad.helper.AdClipboardHelper");
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("writeGiftCode", "com.tencent.mm.plugin.sns.ad.helper.AdClipboardHelper");
            return;
        }
        try {
            com.tencent.mm.sdk.platformtools.b0.d(com.tencent.mm.sdk.platformtools.a3.f181960a, "wx_ad_giftcode", str, null);
        } catch (Throwable th6) {
            th6.toString();
        }
        SnsMethodCalculate.markEndTimeMs("writeGiftCode", "com.tencent.mm.plugin.sns.ad.helper.AdClipboardHelper");
    }
}
