package com.tencent.mm.ui;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.repairer.config.edge2edge.RepairerConfigEdge2EdgeMainFrostedTabBar;

/* loaded from: classes6.dex */
public final class t3 {

    /* renamed from: a, reason: collision with root package name */
    public static final t3 f196665a = new t3();

    public final boolean a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        oh5.g gVar = RepairerConfigEdge2EdgeMainFrostedTabBar.f181739a;
        boolean zBooleanValue = ((Boolean) ((oh5.n) RepairerConfigEdge2EdgeMainFrostedTabBar.f181739a).getValue()).booleanValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Edge2EdgeHelper", "LauncherUIFrostedTabBar Expt: " + zBooleanValue, null);
        return zBooleanValue && Build.VERSION.SDK_INT >= 34 && c(context);
    }

    public final void b(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "<this>");
        if (!c(activity)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Edge2EdgeHelper", "should not enable immersive NavigationBar", null);
            return;
        }
        View decorView = activity.getWindow().getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            viewGroup.setOnHierarchyChangeListener(new s3(activity));
        }
        activity.getWindow().getDecorView().setSystemUiVisibility(activity.getWindow().getDecorView().getSystemUiVisibility() | 512);
    }

    public final boolean c(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        int i16 = Settings.Secure.getInt(context.getContentResolver(), "navigation_mode", 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Edge2EdgeHelper", "navigation_mode: " + i16, null);
        return i16 == 2;
    }
}
