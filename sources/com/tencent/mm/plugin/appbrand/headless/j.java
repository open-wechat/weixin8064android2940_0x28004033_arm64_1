package com.tencent.mm.plugin.appbrand.headless;

import android.content.Context;
import android.os.PowerManager;
import android.os.SystemClock;
import com.tencent.mm.plugin.appbrand.launching.precondition.k0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import j11.w0;

/* loaded from: classes8.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final j f73874a = new j();

    public static final void a(j jVar, PowerManager.WakeLock wakeLock, String str) {
        jVar.getClass();
        if (wakeLock.isHeld()) {
            m2.j("MicroMsg.AppBrandHeadlessStartService", str + ", releaseWakeLock", null);
            ie0.a.c(wakeLock, "com/tencent/mm/plugin/appbrand/headless/AppBrandHeadlessStartService", "releaseWakeLock", "(Landroid/os/PowerManager$WakeLock;Ljava/lang/String;)V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
            wakeLock.release();
            ie0.a.f(wakeLock, "com/tencent/mm/plugin/appbrand/headless/AppBrandHeadlessStartService", "releaseWakeLock", "(Landroid/os/PowerManager$WakeLock;Ljava/lang/String;)V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
        }
    }

    public final PowerManager.WakeLock b(String str) {
        Context context = a3.f181960a;
        Object systemService = context != null ? context.getSystemService("power") : null;
        PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
        if (powerManager == null) {
            return null;
        }
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "wx:appbrand_headless_start");
        wakeLockNewWakeLock.setReferenceCounted(false);
        if (!wakeLockNewWakeLock.isHeld()) {
            m2.j("MicroMsg.AppBrandHeadlessStartService", str + ", acquireWakeLock", null);
            je0.a aVar = new je0.a();
            ThreadLocal threadLocal = je0.c.f279565a;
            aVar.c(60000L);
            ie0.a.d(wakeLockNewWakeLock, aVar.b(), "com/tencent/mm/plugin/appbrand/headless/AppBrandHeadlessStartService", "acquireWakeLock", "(Ljava/lang/String;)Landroid/os/PowerManager$WakeLock;", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "(J)V");
            je0.c.f279565a.set(aVar);
            long jLongValue = ((Long) aVar.a(0)).longValue();
            je0.c.a();
            wakeLockNewWakeLock.acquire(jLongValue);
            ie0.a.f(wakeLockNewWakeLock, "com/tencent/mm/plugin/appbrand/headless/AppBrandHeadlessStartService", "acquireWakeLock", "(Ljava/lang/String;)Landroid/os/PowerManager$WakeLock;", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "(J)V");
        }
        return wakeLockNewWakeLock;
    }

    public final void c(w0 bundle, p pVar) {
        kotlin.jvm.internal.o.g(bundle, "bundle");
        int iHashCode = bundle.hashCode();
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        m2.j("MicroMsg.AppBrandHeadlessStartService", "start with id:" + iHashCode + ", username:" + bundle.f275950a + ", appId:" + bundle.f275952b + ", versionType:" + bundle.f275954c + ", scene:" + bundle.f275967k, null);
        e eVar = new e(iHashCode, jElapsedRealtime, pVar);
        new k0(iHashCode, bundle, new h(iHashCode, eVar), new i(eVar), false, com.tencent.luggage.sdk.launching.p.HEADLESS).a();
    }
}
