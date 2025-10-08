package u74;

import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f370784d;

    public g(WeakReference mNotificationManagerRef) {
        kotlin.jvm.internal.o.g(mNotificationManagerRef, "mNotificationManagerRef");
        this.f370784d = mNotificationManagerRef;
    }

    @Override // java.lang.Runnable
    public void run() {
        zs4.b.g(new f(this));
    }
}
