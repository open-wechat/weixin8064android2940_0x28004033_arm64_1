package tb1;

import com.tencent.mm.plugin.appbrand.debugger.DebuggerShell;
import com.tencent.mm.plugin.appbrand.keylogger.b0;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import vs4.c;

/* loaded from: classes8.dex */
public abstract class a {
    public static final boolean a() throws JSONException {
        long j16;
        long j17;
        Map map = b0.f79260a;
        try {
            JSONObject jSONObject = new JSONObject(r4.I("Luggage.KeyStepUtils", 2, null).getString(String.format("KeyStepLoggerSwitch_%s", KSProcessWeAppLaunch.NAME), ""));
            j16 = jSONObject.getLong("keepTime");
            j17 = jSONObject.getLong("openTime");
        } catch (JSONException unused) {
        }
        boolean z16 = j17 > 0 && System.currentTimeMillis() - j17 < j16;
        if (z16) {
            return true;
        }
        String str = z.f182616a;
        return c.a() || DebuggerShell.f73159d;
    }
}
