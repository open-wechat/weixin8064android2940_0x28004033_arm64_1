package com.tencent.mm.ui.tools;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes12.dex */
public final class v3 {

    /* renamed from: b */
    public static int f197458b = 1;

    /* renamed from: a */
    public static final v3 f197457a = new v3();

    /* renamed from: c */
    public static final Set f197459c = new LinkedHashSet();

    public final void a(r3 r3Var, Activity activity, boolean z16) {
        Window window;
        if (r3Var == null || activity == null) {
            com.tencent.mm.sdk.platformtools.m2.e("KeyBoardHeightProviderUtil", "register: NPE", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("register: activity:");
        sb6.append(activity);
        sb6.append(" , observer: ");
        sb6.append(r3Var);
        sb6.append(" , hasWindowFocus: ");
        sb6.append(activity.hasWindowFocus());
        sb6.append("  isFinishing:");
        sb6.append(activity.isFinishing());
        sb6.append(" decorView:");
        Window window2 = activity.getWindow();
        sb6.append(window2 != null ? window2.getDecorView() : null);
        sb6.append(" observer.getActivity:");
        sb6.append(r3Var.a());
        com.tencent.mm.sdk.platformtools.m2.j("KeyBoardHeightProviderUtil", sb6.toString(), null);
        f197459c.add(r3Var);
        Activity activityA = r3Var.a();
        if (activityA == null || (window = activityA.getWindow()) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("KeyBoardHeightProviderUtil", "setOnApplyWindowInsetsListener fail", null);
            return;
        }
        View decorView = window.getDecorView();
        kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
        decorView.post(new t3(window, activity));
    }

    public final void b(r3 r3Var) {
        Window window;
        Object[] objArr = new Object[2];
        objArr[0] = r3Var != null ? r3Var.a() : null;
        objArr[1] = r3Var;
        com.tencent.mm.sdk.platformtools.m2.j("KeyBoardHeightProviderUtil", "unRegister: activity:%s observer:%s ", objArr);
        if (r3Var != null) {
            f197459c.remove(r3Var);
            Activity activityA = r3Var.a();
            if (activityA == null || (window = activityA.getWindow()) == null) {
                return;
            }
            View decorView = window.getDecorView();
            kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
            decorView.post(new u3(window));
        }
    }
}
