package h21;

import com.tencent.mm.plugin.appbrand.config.WxaProfileAttributes;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class i5 extends HashMap {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaProfileAttributes f258220d;

    public i5(WxaProfileAttributes wxaProfileAttributes) {
        this.f258220d = wxaProfileAttributes;
        put("originalRedirectUrl", wxaProfileAttributes.f73088t);
        put("appServiceType", Integer.valueOf(wxaProfileAttributes.f73081m));
        put("originalFlag", Integer.valueOf(wxaProfileAttributes.f73087s));
        try {
            put("gameIconFlagList", new JSONArray(wxaProfileAttributes.f73089u));
            put("tagsInfo", new JSONObject(wxaProfileAttributes.f73090v));
        } catch (JSONException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("WxaProfileAttributes", "gameIconFlagList Failed to parse JSON: ${e.message}", null);
        }
        put("relievedBuyFlag", Integer.valueOf(this.f258220d.f73083o));
        put("flagshipFlag", Integer.valueOf(this.f258220d.f73084p));
        put("brandOfficialFlag", Integer.valueOf(this.f258220d.f73085q));
        put("showFinancialLicenseFlag", Integer.valueOf(this.f258220d.f73086r));
    }
}
