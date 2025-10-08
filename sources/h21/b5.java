package h21;

import android.database.Cursor;
import android.os.SystemClock;
import android.util.Base64;
import android.util.Pair;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaDynamicInfo$Setting;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.jc;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.vz6;

/* loaded from: classes8.dex */
public final class b5 extends jc {

    /* renamed from: x1, reason: collision with root package name */
    public static final ht4.e0 f258121x1 = jc.initAutoDBInfo(jc.class);

    /* renamed from: s1, reason: collision with root package name */
    public p4 f258122s1;

    /* renamed from: t1, reason: collision with root package name */
    public u4 f258123t1;

    /* renamed from: u1, reason: collision with root package name */
    public WxaAttributes$WxaVersionInfo f258124u1;

    /* renamed from: v1, reason: collision with root package name */
    public List f258125v1 = null;

    /* renamed from: w1, reason: collision with root package name */
    public r4 f258126w1;

    public static JSONObject y0(String str) {
        if (x8.K0(str)) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.WxaAttributes", e16, "createJsonObjectOrNull", new Object[0]);
            return null;
        }
    }

    public p4 D0() {
        if (this.f258122s1 == null) {
            this.f258122s1 = p4.a(this.field_appInfo);
        }
        return this.f258122s1;
    }

    public u4 E0() {
        JSONObject jSONObject;
        if (this.f258123t1 == null) {
            String str = null;
            try {
                jSONObject = new JSONObject(this.field_dynamicInfo);
            } catch (Exception unused) {
                jSONObject = null;
            }
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            this.f258123t1 = new u4();
            boolean z16 = x8.f182599a;
            SystemClock.elapsedRealtime();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("NewSetting");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            this.f258123t1.f258385a.f72988d = jSONObjectOptJSONObject.optInt("Uint32MaxLocalstorageSizeInMB", 5);
            this.f258123t1.f258385a.f72989e = jSONObjectOptJSONObject.optInt("Uint32OpendataMaxLocalstorageSizeInMB", 5);
            this.f258123t1.f258385a.f72990f = jSONObjectOptJSONObject.optInt("MaxCodeSize", 5);
            this.f258123t1.f258385a.f72991g = jSONObjectOptJSONObject.optInt("ExpendedMaxWebviewDepth", 5);
            this.f258123t1.f258385a.f72992h = jSONObjectOptJSONObject.optInt("MaxBackgroundLifespan", 600);
            this.f258123t1.f258385a.f72993i = jSONObjectOptJSONObject.optInt("MaxRequestConcurrent", 10);
            this.f258123t1.f258385a.f72994m = jSONObjectOptJSONObject.optInt("MaxUploadConcurrent", 10);
            this.f258123t1.f258385a.f72995n = jSONObjectOptJSONObject.optInt("MaxDownloadConcurrent", 10);
            this.f258123t1.f258385a.f72996o = jSONObjectOptJSONObject.optInt("MaxWebsocketConnect", 5);
            this.f258123t1.f258385a.f72997p = jSONObjectOptJSONObject.optInt("MaxWorkerConcurrent", 1);
            this.f258123t1.f258385a.f72998q = jSONObjectOptJSONObject.optInt("WebsocketSkipPortCheck", 0) != 0;
            this.f258123t1.f258385a.f72999r = jSONObjectOptJSONObject.optInt("TLSSkipHostnameCheck", 0) != 0;
            this.f258123t1.f258385a.f73000s = jSONObjectOptJSONObject.optInt("Uint32MaxFileStorageSizeInMB", 10);
            this.f258123t1.f258385a.f73001t = jSONObjectOptJSONObject.optInt("Uint32MaxTempFileStorageSizeInMB", 300);
            this.f258123t1.f258385a.f73002u = jSONObjectOptJSONObject.optInt("Uint32MinTempFileStorageSizeInMB", 100);
            this.f258123t1.f258385a.f73003v = jSONObjectOptJSONObject.optInt("CanKeepAliveByAudioPlay", 0) > 0;
            this.f258123t1.f258385a.f73004w = jSONObjectOptJSONObject.optInt("LifeSpanBeforeSuspend", 5);
            this.f258123t1.f258385a.f73005x = jSONObjectOptJSONObject.optInt("LifeSpanAfterSuspend", 300);
            this.f258123t1.f258385a.f73006y = jSONObjectOptJSONObject.optInt("ScanCodeEnableZZM", 0) != 0;
            this.f258123t1.f258385a.f73007z = jSONObjectOptJSONObject.optInt("CanPreFetchData", 0) > 0;
            this.f258123t1.f258385a.A = jSONObjectOptJSONObject.optInt("PreFetchDataWithLocation", 0) > 0;
            this.f258123t1.f258385a.B = jSONObjectOptJSONObject.optInt("CanPeriodFetchData", 0) > 0;
            this.f258123t1.f258385a.C = jSONObjectOptJSONObject.optInt("PeriodFetchData", 0);
            this.f258123t1.f258385a.D = jSONObjectOptJSONObject.optInt("PeriodFetchDataDay", 7);
            this.f258123t1.f258385a.E = jSONObjectOptJSONObject.optInt("GuaranteeFlag", 0);
            this.f258123t1.f258385a.F = jSONObjectOptJSONObject.optInt("CanShowLoadingAdvert", 0) > 0;
            this.f258123t1.f258385a.G = jSONObjectOptJSONObject.optInt("CanShowGameLoadingAdvert", 0) > 0;
            this.f258123t1.f258385a.H = jSONObjectOptJSONObject.optInt("BrandOfficialLabel", 0);
            this.f258123t1.f258385a.I = jSONObjectOptJSONObject.optLong("OpenWxaWaitUpdateMaxMicSec", 13000L);
            this.f258123t1.f258385a.f72987J = jSONObjectOptJSONObject.optLong("OpenWxaWaitUpdateMaxMicSecForWeakNet", 10000L);
            this.f258123t1.f258385a.K = jSONObjectOptJSONObject.optLong("OpenWxaWaitUpdateMinMicSec", 0L);
            this.f258123t1.f258385a.L = jSONObjectOptJSONObject.optLong("NextTryOpenWxaDisMicSec", 10000L);
            this.f258123t1.f258385a.M = jSONObjectOptJSONObject.optString("PreCgiCallByteBeforeLaunch", "").getBytes(StandardCharsets.UTF_8);
            this.f258123t1.f258385a.N = jSONObjectOptJSONObject.optLong("Uint32WxaLibPrivateMaxFileStorageSizeInMB", 200L);
            WxaAttributes$WxaDynamicInfo$Setting wxaAttributes$WxaDynamicInfo$Setting = this.f258123t1.f258385a;
            String strOptString = jSONObjectOptJSONObject.optString("GameABTestControlBytes");
            try {
                if (!x8.K0(strOptString)) {
                    byte[] bArrDecode = Base64.decode(strOptString, 0);
                    vz6 vz6Var = new vz6();
                    vz6Var.parseFrom(bArrDecode);
                    byte[] bArr = vz6Var.f413018d.f181696a;
                    String strTrim = new String(Base64.encode(bArr, 0)).trim();
                    StringBuilder sb6 = new StringBuilder("[");
                    if (bArr != null) {
                        for (int i16 = 0; i16 < bArr.length; i16++) {
                            byte b16 = bArr[i16];
                            if (i16 != 0) {
                                sb6.append(",");
                            }
                            sb6.append((int) b16);
                        }
                    }
                    sb6.append("]");
                    p4 p4VarD0 = D0();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.WxaAttributes", "dl: GameABTestControlBytes[%s]: \"%s\" -> %s -> \"%s\"", p4VarD0 != null ? p4VarD0.f258290c : null, strOptString, sb6, strTrim);
                    str = strTrim;
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.WxaAttributes", e16, "dl: GameABTestControlBytes, error, \"%s\"", strOptString);
            }
            wxaAttributes$WxaDynamicInfo$Setting.P = str;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("NewCategories");
            if (jSONArrayOptJSONArray != null) {
                this.f258123t1.f258386b = new LinkedList();
                for (int i17 = 0; i17 < jSONArrayOptJSONArray.length(); i17++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i17);
                    if (jSONObjectOptJSONObject2 != null) {
                        this.f258123t1.f258386b.add(new Pair(jSONObjectOptJSONObject2.optString("first"), jSONObjectOptJSONObject2.optString("second")));
                    }
                }
            }
        }
        return this.f258123t1;
    }

    public WxaAttributes$WxaVersionInfo F0() {
        if (this.f258124u1 != null || x8.K0(this.field_versionInfo)) {
            return this.f258124u1;
        }
        WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfoA = WxaAttributes$WxaVersionInfo.a(this.field_versionInfo);
        this.f258124u1 = wxaAttributes$WxaVersionInfoA;
        return wxaAttributes$WxaVersionInfoA;
    }

    public final List G0(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            int length = jSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i16);
                q4 q4Var = new q4();
                jSONObject.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "");
                jSONObject.optInt("type");
                JSONObject jSONObject2 = new JSONObject(jSONObject.optString("value", ""));
                q4Var.f258341a = jSONObject2.optString("userName", "");
                q4Var.f258342b = jSONObject2.optString("pagePath", "");
                q4Var.f258343c = jSONObject2.optInt(ProviderConstants.API_COLNAME_FEATURE_VERSION);
                G0(jSONObject.optJSONArray("sub_button_list"));
                arrayList.add(q4Var);
            }
            return arrayList;
        } catch (JSONException unused) {
            return null;
        }
    }

    public String I0() {
        HashMap map = new HashMap();
        map.put("NickName", this.field_nickname);
        map.put("BrandIconURL", this.field_brandIconURL);
        map.put("BigHeadImgUrl", this.field_bigHeadURL);
        map.put("SmallHeadImgUrl", this.field_smallHeadURL);
        map.put("Signature", this.field_signature);
        map.put("WxAppOpt", Integer.valueOf(this.field_appOpt));
        map.put("RegisterSource", y0(this.field_registerSource));
        map.put("WxaAppInfo", y0(this.field_appInfo));
        map.put("WxaAppVersionInfo", y0(this.field_versionInfo));
        map.put("BindWxaInfo", y0(this.field_bindWxaInfo));
        map.put("WxaAppDynamic", y0(this.field_dynamicInfo));
        map.put("MMBizMenu", y0(this.field_bizMenu));
        return new JSONObject(map).toString();
    }

    @Override // gl.jc, ht4.f0
    public void convertFrom(Cursor cursor) {
        super.convertFrom(cursor);
        this.f258122s1 = null;
        this.f258123t1 = null;
        this.f258124u1 = null;
        this.f258125v1 = null;
        this.f258126w1 = null;
    }

    @Override // gl.jc, ht4.f0
    public ht4.e0 getDBInfo() {
        return f258121x1;
    }

    public String toString() {
        return "WxaAttributes{field_username='" + this.field_username + "', field_appId='" + this.field_appId + "', field_nickname='" + this.field_nickname + "', field_signature='" + this.field_signature + "', field_registerSource='" + this.field_registerSource + "', field_appInfo='" + this.field_appInfo + "', field_versionInfo='" + this.field_versionInfo + "', field_bindWxaInfo='" + this.field_bindWxaInfo + "', field_dynamicInfo='" + this.field_dynamicInfo + "', field_bizMenu='" + this.field_bizMenu + "'}";
    }
}
