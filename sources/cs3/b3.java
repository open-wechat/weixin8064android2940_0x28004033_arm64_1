package cs3;

import com.tencent.mm.plugin.sns.ad.jsapi.helper.ApkWatcher;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class b3 extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.StartApkWatcher");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("pkg", "");
        long jOptLong = data.optLong("duration", 0L);
        if (strOptString == null || wk5.n0.K(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.ApkWatcher", "the pkg is empty!!", null);
            b(g(": the pkg is empty"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.StartApkWatcher");
            return;
        }
        ds3.a aVar = ds3.a.f215834d;
        kotlin.jvm.internal.o.d(strOptString);
        SnsMethodCalculate.markStartTimeMs("getOnEvent", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.JsApiEnv");
        SnsMethodCalculate.markEndTimeMs("getOnEvent", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.JsApiEnv");
        o0 o0Var = new o0(env.f17736e);
        synchronized (aVar) {
            SnsMethodCalculate.markStartTimeMs("register", "com.tencent.mm.plugin.sns.ad.jsapi.helper.ApkWatcherManager");
            if (mx3.k.l()) {
                com.tencent.mm.sdk.platformtools.m2.s("SnsAd.ApkWatcherManager", "register, but disable register installReceiver", null);
                SnsMethodCalculate.markEndTimeMs("register", "com.tencent.mm.plugin.sns.ad.jsapi.helper.ApkWatcherManager");
            } else {
                ApkWatcher apkWatcher = ds3.a.f215836f;
                apkWatcher.getClass();
                SnsMethodCalculate.markStartTimeMs("isRegistered", "com.tencent.mm.plugin.sns.ad.jsapi.helper.ApkWatcher");
                boolean z16 = apkWatcher.f153000b;
                SnsMethodCalculate.markEndTimeMs("isRegistered", "com.tencent.mm.plugin.sns.ad.jsapi.helper.ApkWatcher");
                ds3.a.f215835e.put(strOptString, new ds3.c(strOptString, System.currentTimeMillis(), jOptLong <= 0 ? 300000L : jOptLong, o0Var));
                if (!z16) {
                    apkWatcher.c();
                    com.tencent.mm.sdk.platformtools.m2.j("SnsAd.ApkWatcherManager", "the watcher hasn't be registered, start a delay time", null);
                    ds3.a.f215837g.postDelayed(aVar, 60000L);
                }
                com.tencent.mm.sdk.platformtools.m2.j("SnsAd.ApkWatcherManager", "register one pkg to watcher, pkg is ".concat(strOptString), null);
                SnsMethodCalculate.markEndTimeMs("register", "com.tencent.mm.plugin.sns.ad.jsapi.helper.ApkWatcherManager");
            }
        }
        b(l());
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.StartApkWatcher");
    }
}
