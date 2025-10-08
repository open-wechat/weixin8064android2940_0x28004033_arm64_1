package dg4;

import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f211209a;

    /* renamed from: b, reason: collision with root package name */
    public final String f211210b;

    /* renamed from: c, reason: collision with root package name */
    public final String f211211c;

    /* renamed from: d, reason: collision with root package name */
    public final String f211212d;

    /* renamed from: e, reason: collision with root package name */
    public final String f211213e;

    /* renamed from: f, reason: collision with root package name */
    public final String f211214f;

    /* renamed from: g, reason: collision with root package name */
    public final String f211215g;

    /* renamed from: h, reason: collision with root package name */
    public final String f211216h;

    /* renamed from: i, reason: collision with root package name */
    public final String f211217i;

    public e(String str, String str2, String str3) {
        this.f211209a = str;
        this.f211214f = str2;
        JSONObject jSONObject = new JSONObject(str2);
        this.f211210b = jSONObject.optString("orderId");
        jSONObject.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
        this.f211211c = jSONObject.optString("productId");
        jSONObject.optLong("purchaseTime");
        jSONObject.optInt("purchaseState");
        String strOptString = jSONObject.optString("developerPayload");
        ArrayList arrayList = new ArrayList();
        String strSubstring = strOptString;
        while (strSubstring.indexOf("[#]") >= 0) {
            String strSubstring2 = strSubstring.substring(0, strSubstring.indexOf("[#]"));
            strSubstring = strSubstring.substring(strSubstring2.length() + 3);
            arrayList.add(strSubstring2);
        }
        arrayList.add(strSubstring);
        if (arrayList.size() == 3) {
            this.f211212d = (String) arrayList.get(0);
            this.f211217i = (String) arrayList.get(1);
            this.f211216h = (String) arrayList.get(2);
        } else {
            this.f211212d = strOptString;
        }
        this.f211213e = jSONObject.optString("token", jSONObject.optString("purchaseToken"));
        this.f211215g = str3;
    }

    public String toString() {
        return "PurchaseInfo(type:" + this.f211209a + "):" + this.f211214f;
    }

    public e(String str, String str2, String str3, String str4) {
        this.f211211c = str;
        this.f211212d = str2;
        this.f211216h = str3;
        this.f211217i = str4;
    }
}
