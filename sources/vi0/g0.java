package vi0;

import android.graphics.Point;
import android.os.Bundle;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.live2.V2TXLiveDef;
import com.tencent.live2.V2TXLivePremier;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLiveConstants;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.rz3;

/* loaded from: classes13.dex */
public final class g0 {

    /* renamed from: a */
    public static final g0 f381988a = new g0();

    /* renamed from: b */
    public static final oh5.g f381989b = oh5.h.a(e0.f381980d);

    public static final String b(rz3 rz3Var, String url) throws JSONException {
        kotlin.jvm.internal.o.g(url, "url");
        if (rz3Var != null && rz3Var.S > 0) {
            String str = rz3Var.T;
            if (!(str == null || str.length() == 0)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(ProviderConstants.API_PATH, "setEncryptionParams");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("url", url);
                jSONObject2.put("encMode", rz3Var.S);
                String str2 = rz3Var.U;
                if (!(str2 == null || str2.length() == 0)) {
                    jSONObject2.put("encIV", rz3Var.U);
                }
                jSONObject2.put("encKey", rz3Var.T);
                jSONObject.put("params", jSONObject2);
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.d(string);
                return string;
            }
        }
        m2.e("Finder.LiveCoreUtil", "genDecryptionParams error!", null);
        return "";
    }

    public final Point a(int i16, int i17) {
        if (i16 == 0 || i17 == 0) {
            m2.j("Finder.LiveCoreUtil", "calcFloatBallSize invalid, width:" + i16 + ", height:" + i17, null);
            return new Point(c(88), c(132));
        }
        float f16 = i16 / i17;
        m2.j("Finder.LiveCoreUtil", "calcFloatBallSize width:" + i16 + ", height:" + i17 + ", rate:" + f16, null);
        return f16 >= 1.5f ? new Point(c(132), c(88)) : f16 >= 0.6666667f ? new Point(c(108), c(108)) : new Point(c(88), c(132));
    }

    public final int c(int i16) {
        return is4.a.b(a3.f181960a, i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:191:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String d(java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vi0.g0.d(java.lang.String):java.lang.String");
    }

    public final xb5.q e(String str) {
        if (!(str == null || str.length() == 0) && wk5.i0.w(str, "webrtc://", false)) {
            return xb5.q.f422304e;
        }
        return xb5.q.f422303d;
    }

    public final void f(boolean z16) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        V2TXLiveDef.V2TXLiveLogConfig v2TXLiveLogConfig = new V2TXLiveDef.V2TXLiveLogConfig();
        v2TXLiveLogConfig.enableObserver = true;
        v2TXLiveLogConfig.logLevel = 0;
        v2TXLiveLogConfig.enableConsole = false;
        v2TXLiveLogConfig.enableLogFile = false;
        V2TXLivePremier.setLogConfig(v2TXLiveLogConfig);
        V2TXLivePremier.setObserver(new f0());
        if (z16) {
            v2TXLiveLogConfig.logLevel = 0;
            v2TXLiveLogConfig.enableConsole = true;
        } else {
            v2TXLiveLogConfig.logLevel = 4;
        }
        m2.j("Finder.LiveCoreUtil", "initLogConfig: isDebugMode=" + z16 + ", cost=" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
    }

    public final boolean g(int i16, Bundle bundle) {
        if (i16 != 2103) {
            return false;
        }
        String string = bundle != null ? bundle.getString(TXLiveConstants.EVT_DESCRIPTION) : null;
        return string != null && wk5.n0.y(string, "1001", false) && wk5.n0.y(string, "java.io.FileNotFoundException", false);
    }
}
