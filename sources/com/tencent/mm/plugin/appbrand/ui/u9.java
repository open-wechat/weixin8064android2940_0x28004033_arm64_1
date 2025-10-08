package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ui.oj;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class u9 {

    /* renamed from: a, reason: collision with root package name */
    public static final u9 f85023a = new u9();

    public static final void b(AppBrandUI activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        if ((activity instanceof AppBrandPluginUI) || oj.t0()) {
            return;
        }
        WeakReference weakReference = new WeakReference(activity);
        String strA = f85023a.a(activity);
        df0.a.b(new IPCString(strA), r9.f84761d, new s9(strA, weakReference));
    }

    public static final void c(AppBrandUI activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        if (activity instanceof AppBrandPluginUI) {
            return;
        }
        df0.a.b(new IPCString(f85023a.a(activity)), new t9(), null);
    }

    public final String a(AppBrandUI appBrandUI) {
        return appBrandUI.getComponentName().getShortClassName() + '@' + appBrandUI.hashCode();
    }
}
