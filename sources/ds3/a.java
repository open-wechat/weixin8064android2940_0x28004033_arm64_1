package ds3;

import android.os.Handler;
import android.os.Looper;
import com.tencent.mm.plugin.sns.ad.jsapi.helper.ApkWatcher;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import pw3.p;

/* loaded from: classes4.dex */
public final class a implements d, Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final a f215834d;

    /* renamed from: e, reason: collision with root package name */
    public static final Map f215835e;

    /* renamed from: f, reason: collision with root package name */
    public static final ApkWatcher f215836f;

    /* renamed from: g, reason: collision with root package name */
    public static final Handler f215837g;

    static {
        a aVar = new a();
        f215834d = aVar;
        f215835e = new LinkedHashMap();
        f215836f = new ApkWatcher(aVar);
        f215837g = new Handler(Looper.getMainLooper());
    }

    public final synchronized void a(String pkg) {
        Map map;
        SnsMethodCalculate.markStartTimeMs("unregister", "com.tencent.mm.plugin.sns.ad.jsapi.helper.ApkWatcherManager");
        o.g(pkg, "pkg");
        try {
            map = f215835e;
            map.remove(pkg);
        } catch (Throwable th6) {
            p.c("SnsAd.ApkWatcherManager", th6);
        }
        if (map.isEmpty()) {
            f215837g.removeCallbacks(this);
            f215836f.d();
            m2.j("SnsAd.ApkWatcherManager", "the pkg map is empty, unregister watcher!!", null);
            SnsMethodCalculate.markEndTimeMs("unregister", "com.tencent.mm.plugin.sns.ad.jsapi.helper.ApkWatcherManager");
        } else {
            SnsMethodCalculate.markEndTimeMs("unregister", "com.tencent.mm.plugin.sns.ad.jsapi.helper.ApkWatcherManager");
        }
    }

    @Override // java.lang.Runnable
    public synchronized void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.jsapi.helper.ApkWatcherManager");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = ((LinkedHashMap) f215835e).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            c cVar = (c) entry.getValue();
            cVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getStartTime", "com.tencent.mm.plugin.sns.ad.jsapi.helper.InstallPkgData");
            SnsMethodCalculate.markEndTimeMs("getStartTime", "com.tencent.mm.plugin.sns.ad.jsapi.helper.InstallPkgData");
            long j16 = cVar.f215839b;
            c cVar2 = (c) entry.getValue();
            cVar2.getClass();
            SnsMethodCalculate.markStartTimeMs("getDelayDuration", "com.tencent.mm.plugin.sns.ad.jsapi.helper.InstallPkgData");
            SnsMethodCalculate.markEndTimeMs("getDelayDuration", "com.tencent.mm.plugin.sns.ad.jsapi.helper.InstallPkgData");
            if (j16 + cVar2.f215840c <= jCurrentTimeMillis) {
                it.remove();
            }
        }
        if (f215835e.isEmpty()) {
            f215836f.d();
            m2.j("SnsAd.ApkWatcherManager", "the pkg map is empty, unregister watcher in timer !!", null);
        } else {
            f215837g.postDelayed(this, 60000L);
            m2.j("SnsAd.ApkWatcherManager", "the pkg map is not empty, make new time delay!!", null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.jsapi.helper.ApkWatcherManager");
    }
}
