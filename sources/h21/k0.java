package h21;

import android.os.SystemClock;
import android.webkit.WebSettings;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes6.dex */
public final class k0 {

    /* renamed from: a */
    public static final AtomicReference f258229a = new AtomicReference();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object] */
    public static final String a() {
        String string;
        AtomicReference atomicReference = f258229a;
        String str = (String) atomicReference.get();
        if (!(str == null || str.length() == 0)) {
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.WXA.FULL.AppBrandNetworkConfigUserAgentHelper", "getSystemUserAgent by memory cache", null);
            kotlin.jvm.internal.o.d(str);
            return str;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        je.f fVarS = com.tencent.mm.sdk.platformtools.r4.I("AppBrandNetworkConfigUserAgentHelper", 2, null).s("UserAgent");
        String strR = "";
        if (fVarS instanceof je.f) {
            string = ((je.f) fVarS).R();
        } else if (fVarS == 0 || (string = fVarS.toString()) == null) {
            string = "";
        }
        boolean zA = com.tencent.mm.plugin.appbrand.utils.s4.a();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        String str2 = "Luggage.Utils.Profile";
        if (jElapsedRealtime2 <= 32 || !zA) {
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.Utils.Profile", "runProfiled:log:Luggage.WXA.FULL.AppBrandNetworkConfigUserAgentHelper: getSystemUserAgent try mmkv cost " + jElapsedRealtime2 + " ms result:" + string + " isMainThread: " + zA + ' ', null);
        } else {
            str2 = "Luggage.Utils.Profile";
            com.tencent.mm.sdk.platformtools.m2.s(str2, "block main thread and skip " + ((int) (jElapsedRealtime2 / 16)) + " frames! runProfiled:log:Luggage.WXA.FULL.AppBrandNetworkConfigUserAgentHelper: getSystemUserAgent try mmkv cost " + jElapsedRealtime2 + " ms result:" + string + " isMainThread: " + zA + ' ', null);
        }
        if (fVarS == 0 || fVarS.length() == 0) {
            long jElapsedRealtime3 = SystemClock.elapsedRealtime();
            try {
                String defaultUserAgent = WebSettings.getDefaultUserAgent(com.tencent.mm.sdk.platformtools.a3.f181960a);
                kotlin.jvm.internal.o.d(defaultUserAgent);
                fVarS = defaultUserAgent;
            } catch (Throwable unused) {
                String property = System.getProperty("http.agent");
                fVarS = property;
                if (property == null) {
                    fVarS = "";
                }
            }
            if (fVarS instanceof je.f) {
                strR = fVarS.R();
            } else {
                String string2 = fVarS.toString();
                if (string2 != null) {
                    strR = string2;
                }
            }
            boolean zA2 = com.tencent.mm.plugin.appbrand.utils.s4.a();
            long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime3;
            if (jElapsedRealtime4 <= 32 || !zA2) {
                com.tencent.mm.sdk.platformtools.m2.j(str2, "runProfiled:log:Luggage.WXA.FULL.AppBrandNetworkConfigUserAgentHelper: getSystemUserAgent by webkit cost " + jElapsedRealtime4 + " ms result:" + strR + " isMainThread: " + zA2 + ' ', null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.s(str2, "block main thread and skip " + ((int) (jElapsedRealtime4 / 16)) + " frames! runProfiled:log:Luggage.WXA.FULL.AppBrandNetworkConfigUserAgentHelper: getSystemUserAgent by webkit cost " + jElapsedRealtime4 + " ms result:" + strR + " isMainThread: " + zA2 + ' ', null);
            }
        }
        atomicReference.set(fVarS);
        return fVarS;
    }
}
