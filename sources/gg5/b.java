package gg5;

import android.content.Context;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityManager;

/* loaded from: classes7.dex */
public class b {

    /* renamed from: c, reason: collision with root package name */
    public static AccessibilityManager f246895c;

    /* renamed from: d, reason: collision with root package name */
    public static b f246896d;

    /* renamed from: a, reason: collision with root package name */
    public boolean f246897a;

    /* renamed from: b, reason: collision with root package name */
    public long f246898b;

    public b(Context context) {
        f246895c = (AccessibilityManager) context.getApplicationContext().getSystemService("accessibility");
    }

    public static b a(Context context) {
        if (f246896d == null) {
            f246896d = new b(context);
        }
        return f246896d;
    }

    public boolean b() {
        AccessibilityManager accessibilityManager;
        if (SystemClock.uptimeMillis() - this.f246898b > 2000 && (accessibilityManager = f246895c) != null) {
            this.f246897a = accessibilityManager.isEnabled() && f246895c.isTouchExplorationEnabled();
            this.f246898b = SystemClock.uptimeMillis();
        }
        return this.f246897a;
    }
}
