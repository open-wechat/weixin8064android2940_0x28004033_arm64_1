package s03;

import android.os.Handler;
import android.os.Looper;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class w {

    /* renamed from: a */
    public static final q3 f351369a = new q3(ee5.b.a("LiteAppUtils"));

    /* renamed from: b */
    public static final Handler f351370b = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    public static final String[] f351371c = {"_display_name", "_data", "date_added"};

    /* renamed from: d */
    public static final Map f351372d = new r();

    /* renamed from: e */
    public static final Map f351373e = new s();

    public static int a(JSONObject jSONObject) throws JSONException {
        if (!jSONObject.has("nextAnimIn")) {
            return R.anim.ea;
        }
        String string = jSONObject.getString("nextAnimIn");
        Map map = f351372d;
        return !((HashMap) map).containsKey(string) ? R.anim.ea : ((Integer) ((HashMap) map).get(string)).intValue();
    }

    public static int b(JSONObject jSONObject) throws JSONException {
        if (!jSONObject.has("currentAnimOut")) {
            return R.anim.e6;
        }
        String string = jSONObject.getString("currentAnimOut");
        Map map = f351373e;
        return !((HashMap) map).containsKey(string) ? R.anim.e6 : ((Integer) ((HashMap) map).get(string)).intValue();
    }

    public static String[] c(String str, boolean z16) throws UnsupportedEncodingException {
        String str2;
        String[] strArr = new String[2];
        if (z16) {
            try {
                str = URLDecoder.decode(str, rv.f32703b);
            } catch (Exception e16) {
                m2.n("LiteAppUtils", e16, "", new Object[0]);
            }
        }
        String[] strArrSplit = str.split("\\?");
        if (strArrSplit.length > 1) {
            strArr[0] = strArrSplit[0];
            str2 = strArrSplit[1];
        } else if (str.contains("=")) {
            strArr[0] = null;
            str2 = strArrSplit[0];
        } else {
            strArr[0] = strArrSplit[0];
            str2 = null;
        }
        lf0.g gVar = new lf0.g();
        if (str2 != null) {
            for (String str3 : str2.split("&")) {
                String[] strArrSplit2 = str3.split("=");
                if (strArrSplit2 != null && strArrSplit2.length >= 2) {
                    gVar.h(strArrSplit2[0].trim(), strArrSplit2[1].trim());
                }
            }
        }
        strArr[1] = gVar.toString();
        return strArr;
    }
}
