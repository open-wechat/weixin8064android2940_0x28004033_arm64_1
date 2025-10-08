package qr3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public String f339401a;

    /* renamed from: b, reason: collision with root package name */
    public String f339402b;

    /* renamed from: c, reason: collision with root package name */
    public String f339403c;

    /* renamed from: d, reason: collision with root package name */
    public String f339404d;

    /* renamed from: e, reason: collision with root package name */
    public int f339405e;

    /* renamed from: f, reason: collision with root package name */
    public long f339406f;

    public static d a(String str) {
        SnsMethodCalculate.markStartTimeMs("parseFromExtJson", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.ShareGiveHBCardInfo");
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("parseFromExtJson", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.ShareGiveHBCardInfo");
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("subCardType");
            if (iOptInt != 4) {
                SnsMethodCalculate.markEndTimeMs("parseFromExtJson", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.ShareGiveHBCardInfo");
                return null;
            }
            d dVar = new d();
            dVar.f339402b = jSONObject.optString("giveCardId");
            dVar.f339405e = iOptInt;
            dVar.f339403c = jSONObject.optString("senderUserName");
            dVar.f339404d = jSONObject.optString("senderNickName");
            dVar.f339406f = jSONObject.optLong("shareTime");
            SnsMethodCalculate.markEndTimeMs("parseFromExtJson", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.ShareGiveHBCardInfo");
            return dVar;
        } catch (Exception e16) {
            m2.e("ShareGiveHBCardInfo", "toExtInfoJsonString, exp=" + e16.toString(), null);
            SnsMethodCalculate.markEndTimeMs("parseFromExtJson", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.ShareGiveHBCardInfo");
            return null;
        }
    }

    public static d b(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.ShareGiveHBCardInfo");
        if (map == null || map.size() == 0 || TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.ShareGiveHBCardInfo");
            return null;
        }
        String str2 = str + ".giveHBCardInfo";
        if (!map.containsKey(str2)) {
            SnsMethodCalculate.markEndTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.ShareGiveHBCardInfo");
            return null;
        }
        d dVar = new d();
        String str3 = (String) map.get(str2 + ".twistCardId");
        boolean z16 = x8.f182599a;
        if (str3 == null) {
            str3 = "";
        }
        dVar.f339401a = str3;
        String str4 = (String) map.get(str2 + ".giveCardId");
        if (str4 == null) {
            str4 = "";
        }
        dVar.f339402b = str4;
        String str5 = (String) map.get(str2 + ".senderUserName");
        if (str5 == null) {
            str5 = "";
        }
        dVar.f339403c = str5;
        String str6 = (String) map.get(str2 + ".senderNickName");
        dVar.f339404d = str6 != null ? str6 : "";
        dVar.f339405e = x8.D1((String) map.get(str2 + ".subCardType"), 0);
        dVar.f339406f = x8.E1((String) map.get(str2 + ".shareTime"));
        SnsMethodCalculate.markEndTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.ShareGiveHBCardInfo");
        return dVar;
    }

    public String c() {
        SnsMethodCalculate.markStartTimeMs("toExtInfoJsonString", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.ShareGiveHBCardInfo");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("giveCardId", this.f339402b);
            jSONObject.put("subCardType", this.f339405e);
            jSONObject.put("cardType", 2);
            jSONObject.put("senderUserName", this.f339403c);
            jSONObject.put("senderNickName", this.f339404d);
            jSONObject.put("shareTime", this.f339406f);
            String string = jSONObject.toString();
            SnsMethodCalculate.markEndTimeMs("toExtInfoJsonString", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.ShareGiveHBCardInfo");
            return string;
        } catch (Exception e16) {
            m2.e("ShareGiveHBCardInfo", "toExtInfoJsonString, exp=" + e16.toString(), null);
            SnsMethodCalculate.markEndTimeMs("toExtInfoJsonString", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.ShareGiveHBCardInfo");
            return "";
        }
    }
}
