package u74;

import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f370803d;

    public o(WeakReference mNotificationManagerRef) {
        kotlin.jvm.internal.o.g(mNotificationManagerRef, "mNotificationManagerRef");
        this.f370803d = mNotificationManagerRef;
    }

    @Override // java.lang.Runnable
    public void run() {
        zs4.b.g(new n(this));
    }
}
