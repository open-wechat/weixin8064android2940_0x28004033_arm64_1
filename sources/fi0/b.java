package fi0;

import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;

/* loaded from: classes9.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f229435a;

    static {
        AppUIForegroundOwner appUIForegroundOwner = AppUIForegroundOwner.INSTANCE;
        f229435a = appUIForegroundOwner.isForeground();
        appUIForegroundOwner.addLifecycleCallback(new a());
        f229435a = appUIForegroundOwner.isForeground();
    }
}
