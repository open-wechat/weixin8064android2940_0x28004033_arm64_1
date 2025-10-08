package f81;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    public String f227187a = "";

    /* renamed from: b, reason: collision with root package name */
    public String f227188b = "";

    /* renamed from: c, reason: collision with root package name */
    public Integer f227189c = null;

    /* renamed from: d, reason: collision with root package name */
    public Boolean f227190d = null;

    /* renamed from: e, reason: collision with root package name */
    public Integer f227191e = null;

    public boolean a() {
        return (TextUtils.isEmpty(this.f227187a) || this.f227187a.equals("<unknown ssid>") || TextUtils.isEmpty(this.f227188b) || this.f227188b.equals("02:00:00:00:00:00")) ? false : true;
    }

    public JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("SSID", this.f227187a);
        jSONObject.put("BSSID", this.f227188b);
        Boolean bool = this.f227190d;
        if (bool != null) {
            jSONObject.put("secure", bool);
        }
        Integer num = this.f227189c;
        if (num != null) {
            jSONObject.put("signalStrength", num);
        }
        Integer num2 = this.f227191e;
        if (num2 != null) {
            jSONObject.put("frequency", num2);
        }
        return jSONObject;
    }

    public String toString() {
        return "WiFiItem{mSsid='" + this.f227187a + "', mBssid='" + this.f227188b + "', mSignalStrength=" + this.f227189c + ", mSecurity=" + this.f227190d + ", frequency=" + this.f227191e + '}';
    }
}
