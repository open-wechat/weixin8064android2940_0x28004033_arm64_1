package fs3;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import java.net.URLEncoder;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.m2;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f233164a = new a();

    public static void c(a aVar, String channel, String header, String content, String extra1, String extra2, int i16, Object obj) {
        SnsMethodCalculate.markStartTimeMs("kvReport$default", "com.tencent.mm.plugin.sns.ad.landingpage.AdChannelKvReporter");
        if ((i16 & 8) != 0) {
            extra1 = "";
        }
        if ((i16 & 16) != 0) {
            extra2 = "";
        }
        aVar.getClass();
        SnsMethodCalculate.markStartTimeMs(r61.h.NAME, "com.tencent.mm.plugin.sns.ad.landingpage.AdChannelKvReporter");
        o.g(channel, "channel");
        o.g(header, "header");
        o.g(content, "content");
        o.g(extra1, "extra1");
        o.g(extra2, "extra2");
        g0.INSTANCE.c(28131, channel, header, content, extra1, extra2);
        SnsMethodCalculate.markEndTimeMs(r61.h.NAME, "com.tencent.mm.plugin.sns.ad.landingpage.AdChannelKvReporter");
        SnsMethodCalculate.markEndTimeMs("kvReport$default", "com.tencent.mm.plugin.sns.ad.landingpage.AdChannelKvReporter");
    }

    public final void a(String str, m2 m2Var, String str2) {
        SnsMethodCalculate.markStartTimeMs("checkKvReport", "com.tencent.mm.plugin.sns.ad.landingpage.AdChannelKvReporter");
        try {
        } catch (Throwable th6) {
            th = th6;
        }
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("checkKvReport", "com.tencent.mm.plugin.sns.ad.landingpage.AdChannelKvReporter");
            return;
        }
        if (m2Var == null) {
            SnsMethodCalculate.markEndTimeMs("checkKvReport", "com.tencent.mm.plugin.sns.ad.landingpage.AdChannelKvReporter");
            return;
        }
        if (str2 == null) {
            SnsMethodCalculate.markEndTimeMs("checkKvReport", "com.tencent.mm.plugin.sns.ad.landingpage.AdChannelKvReporter");
            return;
        }
        try {
            String strB = b(m2Var);
            String strEncode = URLEncoder.encode(strB, rv.f32703b);
            String strEncode2 = URLEncoder.encode(str2, rv.f32703b);
            int length = str.length() + strEncode.length() + strEncode2.length();
            com.tencent.mm.sdk.platformtools.m2.j("AdChannelKvReporter", "channel=" + str + ", header.len=" + strB.length() + ", content.len=" + str2.length() + ", encodedHeader.len=" + strEncode.length() + ", encodedContent.len=" + strEncode2.length() + ", total=" + length, null);
            if (length < 7168) {
                c(this, str, strEncode, strEncode2, null, null, 24, null);
                g0.INSTANCE.y(1612, 114);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("AdChannelKvReporter", "content too long for kv", null);
                g0.INSTANCE.y(1612, 115);
            }
        } catch (Throwable th7) {
            th = th7;
            com.tencent.mm.sdk.platformtools.m2.e("AdChannelKvReporter", "checkKvReport exp=" + th, null);
            SnsMethodCalculate.markEndTimeMs("checkKvReport", "com.tencent.mm.plugin.sns.ad.landingpage.AdChannelKvReporter");
        }
        SnsMethodCalculate.markEndTimeMs("checkKvReport", "com.tencent.mm.plugin.sns.ad.landingpage.AdChannelKvReporter");
    }

    public final String b(m2 m2Var) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("convertHeaderToJsonStr", "com.tencent.mm.plugin.sns.ad.landingpage.AdChannelKvReporter");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(TPDownloadProxyEnum.USER_NETWORK_TYPE, m2Var.f404599e);
        jSONObject.put("os_type", m2Var.f404602h);
        jSONObject.put("oaid", m2Var.f404604m);
        jSONObject.put("imei", m2Var.f404605n);
        jSONObject.put("ua", m2Var.f404608q);
        jSONObject.put("common_device_id", m2Var.f404609r);
        jSONObject.put("waid", m2Var.f404610s);
        jSONObject.put("pkg_name", m2Var.f404611t);
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        SnsMethodCalculate.markEndTimeMs("convertHeaderToJsonStr", "com.tencent.mm.plugin.sns.ad.landingpage.AdChannelKvReporter");
        return string;
    }
}
