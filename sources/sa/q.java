package sa;

import android.text.TextUtils;
import com.google.android.gms.measurement.AppMeasurement;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class q {

    /* renamed from: d, reason: collision with root package name */
    public static final long f354184d = TimeUnit.DAYS.toMillis(7);

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f354185e = 0;

    /* renamed from: a, reason: collision with root package name */
    public final String f354186a;

    /* renamed from: b, reason: collision with root package name */
    public final String f354187b;

    /* renamed from: c, reason: collision with root package name */
    public final long f354188c;

    public q(String str, String str2, long j16) {
        this.f354186a = str;
        this.f354187b = str2;
        this.f354188c = j16;
    }

    public static q a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("{")) {
            return new q(str, null, 0L);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new q(jSONObject.getString("token"), jSONObject.getString("appVersion"), jSONObject.getLong(AppMeasurement.Param.TIMESTAMP));
        } catch (JSONException e16) {
            new StringBuilder(String.valueOf(e16).length() + 23);
            return null;
        }
    }

    public final boolean b(String str) {
        return System.currentTimeMillis() > this.f354188c + f354184d || !str.equals(this.f354187b);
    }
}
