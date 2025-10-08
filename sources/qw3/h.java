package qw3;

import android.content.IntentFilter;
import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcher;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import mx3.k;

/* loaded from: classes4.dex */
public final class h {

    /* renamed from: e, reason: collision with root package name */
    public static h f340687e;

    /* renamed from: b, reason: collision with root package name */
    public boolean f340689b = false;

    /* renamed from: c, reason: collision with root package name */
    public final Map f340690c = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public ApkInstalledWatcher f340688a = new f(this, null);

    /* renamed from: d, reason: collision with root package name */
    public final g f340691d = new g(this, null);

    public static boolean a(h hVar) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
        hVar.getClass();
        SnsMethodCalculate.markStartTimeMs("hasWatcherInfo", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
        synchronized (hVar.f340690c) {
            try {
                z16 = !((HashMap) hVar.f340690c).isEmpty();
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("hasWatcherInfo", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("hasWatcherInfo", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
        return z16;
    }

    public static void b(h hVar) {
        ApkInstalledWatcher apkInstalledWatcher;
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
        synchronized (hVar) {
            SnsMethodCalculate.markStartTimeMs("unregisterWatcher", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
            try {
                apkInstalledWatcher = hVar.f340688a;
            } catch (Throwable unused) {
                m2.e("ApkInstalledWatcherManager", "unregister ApkInstalledWatcher failed", null);
            }
            if (apkInstalledWatcher == null || !hVar.f340689b) {
                SnsMethodCalculate.markEndTimeMs("unregisterWatcher", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
            } else {
                a3.f181960a.unregisterReceiver(apkInstalledWatcher);
                hVar.f340689b = false;
                m2.j("ApkInstalledWatcherManager", "unregisterWatcher: the watcher is to be unregistered", null);
                SnsMethodCalculate.markEndTimeMs("unregisterWatcher", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
            }
        }
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
    }

    public static synchronized h f() {
        h hVar;
        SnsMethodCalculate.markStartTimeMs("instance", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
        if (f340687e == null) {
            f340687e = new h();
        }
        hVar = f340687e;
        SnsMethodCalculate.markEndTimeMs("instance", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
        return hVar;
    }

    public static synchronized void i(i iVar) {
        SnsMethodCalculate.markStartTimeMs("watchStatic", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
        try {
        } catch (Throwable unused) {
            m2.e("ApkInstalledWatcherManager", "watchStatic: watch info failed!", null);
        }
        if (k.l()) {
            m2.s("ApkInstalledWatcherManager", "watchStatic, but disable register installReceiver", null);
            SnsMethodCalculate.markEndTimeMs("watchStatic", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
        } else {
            f().h(iVar);
            SnsMethodCalculate.markEndTimeMs("watchStatic", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
        }
    }

    public final void c(i iVar) {
        SnsMethodCalculate.markStartTimeMs("addTargetPackage", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
        synchronized (this.f340690c) {
            try {
                ((HashMap) this.f340690c).put(iVar.f340692a, iVar);
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("addTargetPackage", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("addTargetPackage", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
    }

    public final boolean d(i iVar) {
        SnsMethodCalculate.markStartTimeMs("checkWatchInfo", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
        if (iVar == null) {
            SnsMethodCalculate.markEndTimeMs("checkWatchInfo", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
            return false;
        }
        int i16 = iVar.f340701j;
        String str = iVar.f340692a;
        if (i16 == 1 || i16 == 2) {
            StringBuilder sb6 = new StringBuilder("checkWatchInfo is called, the apkPackage is ");
            sb6.append(str);
            sb6.append(", uxInfo is ");
            String str2 = iVar.f340694c;
            sb6.append(str2);
            m2.j("ApkInstalledWatcherManager", sb6.toString(), null);
            if (!x8.N0(str, str2)) {
                SnsMethodCalculate.markEndTimeMs("checkWatchInfo", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
                return true;
            }
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(iVar.f340693b)) {
            SnsMethodCalculate.markEndTimeMs("checkWatchInfo", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
            return true;
        }
        m2.j("ApkInstalledWatcherManager", "checkWatchInfo is called, the input param is invalid", null);
        SnsMethodCalculate.markEndTimeMs("checkWatchInfo", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
        return false;
    }

    public final void e() {
        SnsMethodCalculate.markStartTimeMs("clearWatcherInfoExpired", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
        synchronized (this.f340690c) {
            try {
                Iterator it = ((HashMap) this.f340690c).entrySet().iterator();
                if (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (entry.getValue() != null) {
                        if (((i) entry.getValue()).f340697f + 300000 < SystemClock.elapsedRealtime()) {
                            it.remove();
                        }
                    } else {
                        it.remove();
                    }
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("clearWatcherInfoExpired", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("clearWatcherInfoExpired", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
    }

    public final synchronized void g() {
        SnsMethodCalculate.markStartTimeMs("registerWatcher", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
        try {
            if (this.f340688a == null) {
                this.f340688a = new f(this, null);
            }
        } catch (Throwable unused) {
            m2.e("ApkInstalledWatcherManager", "register ApkInstalledWatcher failed", null);
        }
        if (this.f340689b) {
            SnsMethodCalculate.markEndTimeMs("registerWatcher", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
        } else {
            m2.j("ApkInstalledWatcherManager", "registerWatcher: the watcher is to be registered", null);
            SnsMethodCalculate.markStartTimeMs("getIntentFilter", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
            intentFilter.addDataScheme("package");
            SnsMethodCalculate.markEndTimeMs("getIntentFilter", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
            a3.f181960a.registerReceiver(this.f340688a, intentFilter);
            this.f340689b = true;
            SnsMethodCalculate.markEndTimeMs("registerWatcher", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
        }
    }

    public final synchronized void h(i iVar) {
        SnsMethodCalculate.markStartTimeMs("watch", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
        m2.j("ApkInstalledWatcherManager", "watch is called", null);
        if (!d(iVar)) {
            SnsMethodCalculate.markEndTimeMs("watch", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
            return;
        }
        g();
        c(iVar);
        e();
        g gVar = this.f340691d;
        gVar.getClass();
        SnsMethodCalculate.markStartTimeMs("startTimer", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager$WatcherTimer");
        if (gVar.f340685d) {
            m2.j("ApkInstalledWatcherManager", "startTimer is called, the timer is started!", null);
        } else {
            gVar.f340685d = true;
            x3.i(gVar, 300000L);
            m2.j("ApkInstalledWatcherManager", "startTimer is called, the timer is to start.", null);
        }
        SnsMethodCalculate.markEndTimeMs("startTimer", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager$WatcherTimer");
        SnsMethodCalculate.markEndTimeMs("watch", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
    }
}
