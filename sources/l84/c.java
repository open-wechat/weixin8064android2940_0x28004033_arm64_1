package l84;

import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f296692d;

    public c(WeakReference mNotificationManagerRef) {
        kotlin.jvm.internal.o.g(mNotificationManagerRef, "mNotificationManagerRef");
        this.f296692d = mNotificationManagerRef;
    }

    @Override // java.lang.Runnable
    public void run() {
        zs4.b.g(new b(this));
    }
}
