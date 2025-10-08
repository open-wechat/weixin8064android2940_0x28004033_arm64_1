package vz0;

import android.os.Bundle;
import android.os.Message;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class i0 {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.mm.ui.mmfb.sdk.l f387243a;

    /* renamed from: b, reason: collision with root package name */
    public final h0 f387244b;

    /* renamed from: c, reason: collision with root package name */
    public q3 f387245c;

    public i0(com.tencent.mm.ui.mmfb.sdk.l lVar, h0 h0Var) {
        this.f387243a = lVar;
        this.f387244b = h0Var;
    }

    public static void a(i0 i0Var, int i16, String str) {
        i0Var.getClass();
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.arg1 = i16;
        messageObtain.obj = str;
        i0Var.f387245c.sendMessage(messageObtain);
    }

    public static Bundle b(JSONObject jSONObject) {
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
            Double dValueOf = Double.valueOf(jSONObject.optDouble(next));
            String strOptString = jSONObject.optString(next);
            int i16 = 0;
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() <= 0) {
                bundle.putStringArray(next, new String[0]);
            } else if (jSONArrayOptJSONArray != null && !Double.isNaN(jSONArrayOptJSONArray.optDouble(0))) {
                double[] dArr = new double[jSONArrayOptJSONArray.length()];
                while (i16 < jSONArrayOptJSONArray.length()) {
                    dArr[i16] = jSONArrayOptJSONArray.optDouble(i16);
                    i16++;
                }
                bundle.putDoubleArray(next, dArr);
            } else if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.optString(0) != null) {
                String[] strArr = new String[jSONArrayOptJSONArray.length()];
                while (i16 < jSONArrayOptJSONArray.length()) {
                    strArr[i16] = jSONArrayOptJSONArray.optString(i16);
                    i16++;
                }
                bundle.putStringArray(next, strArr);
            } else if (!dValueOf.isNaN()) {
                bundle.putDouble(next, dValueOf.doubleValue());
            } else if (strOptString != null) {
                bundle.putString(next, strOptString);
            } else {
                System.err.println("unable to transform json to bundle " + next);
            }
        }
        return bundle;
    }

    public void c() {
        this.f387245c = new f0(this);
        Bundle bundle = new Bundle();
        bundle.putString("client_id", "290293790992170");
        bundle.putString("client_secret", a3.f181960a.getString(R.string.c8f));
        bundle.putString("grant_type", "fb_exchange_token");
        com.tencent.mm.ui.mmfb.sdk.l lVar = this.f387243a;
        bundle.putString("fb_exchange_token", lVar.f196073a);
        ot4.d.b(new com.tencent.mm.ui.mmfb.sdk.b(new com.tencent.mm.ui.mmfb.sdk.d(lVar), "oauth/access_token", bundle, "GET", new g0(this), null), "AsyncFacebookRunner_request");
    }
}
