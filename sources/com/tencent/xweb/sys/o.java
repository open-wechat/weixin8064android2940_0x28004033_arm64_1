package com.tencent.xweb.sys;

import android.os.Looper;
import android.os.SystemClock;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.WebView;
import gg5.w3;
import gg5.x3;
import java.util.concurrent.atomic.AtomicBoolean;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f204557a;

    /* renamed from: b, reason: collision with root package name */
    public static Boolean f204558b;

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f204559c = new AtomicBoolean(false);

    public static void a() {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("Calling WebView methods on another thread than the UI thread.");
        }
        if (f204559c.getAndSet(true)) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        w3.f("SysWebFactory.PreIniter", "ensureSystemWebViewGlobalLooper, init system webview");
        CookieManager.getInstance();
        CookieSyncManager.createInstance(XWalkEnvironment.f321769c);
        new WebView(XWalkEnvironment.f321769c).destroy();
        w3.f("SysWebFactory.PreIniter", "ensureSystemWebViewGlobalLooper cost=" + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms");
    }

    public static boolean b() {
        if (f204558b == null) {
            f204558b = Boolean.valueOf(x3.a("SysWebFactory.PreIniter", false).getBoolean("isEnforceMainLooper", false));
        }
        return f204558b.booleanValue();
    }
}
