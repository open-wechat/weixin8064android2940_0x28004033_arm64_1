package ep1;

import com.google.android.gms.measurement.AppMeasurement;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public String f222745a;

    /* renamed from: b, reason: collision with root package name */
    public String f222746b;

    /* renamed from: c, reason: collision with root package name */
    public long f222747c;

    /* renamed from: d, reason: collision with root package name */
    public String f222748d;

    /* renamed from: e, reason: collision with root package name */
    public int f222749e;

    public static g a(JSONObject jSONObject) {
        g gVar = new g();
        gVar.f222745a = jSONObject.optString("bill_id");
        gVar.f222746b = jSONObject.optString("trans_id");
        gVar.f222747c = jSONObject.optLong(AppMeasurement.Param.TIMESTAMP, 0L);
        gVar.f222748d = jSONObject.optString("desc");
        gVar.f222749e = jSONObject.optInt("fee", 0);
        return gVar;
    }
}
