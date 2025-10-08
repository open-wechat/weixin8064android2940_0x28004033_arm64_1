package s3;

import android.content.ComponentName;
import android.content.Context;
import android.os.PowerManager;

/* loaded from: classes8.dex */
public final class t extends y {

    /* renamed from: a, reason: collision with root package name */
    public final Context f351650a;

    /* renamed from: b, reason: collision with root package name */
    public final PowerManager.WakeLock f351651b;

    /* renamed from: c, reason: collision with root package name */
    public final PowerManager.WakeLock f351652c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f351653d;

    public t(Context context, ComponentName componentName) {
        super(componentName);
        this.f351650a = context.getApplicationContext();
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
        this.f351651b = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
        PowerManager.WakeLock wakeLockNewWakeLock2 = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
        this.f351652c = wakeLockNewWakeLock2;
        wakeLockNewWakeLock2.setReferenceCounted(false);
    }

    @Override // s3.y
    public void a() {
        synchronized (this) {
            if (this.f351653d) {
                this.f351653d = false;
                PowerManager.WakeLock wakeLock = this.f351652c;
                ie0.a.c(wakeLock, "androidx/core/app/JobIntentService$CompatWorkEnqueuer", "serviceProcessingFinished", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                wakeLock.release();
                ie0.a.f(wakeLock, "androidx/core/app/JobIntentService$CompatWorkEnqueuer", "serviceProcessingFinished", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
            }
        }
    }

    @Override // s3.y
    public void b() {
        synchronized (this) {
            if (!this.f351653d) {
                this.f351653d = true;
                PowerManager.WakeLock wakeLock = this.f351652c;
                je0.a aVar = new je0.a();
                ThreadLocal threadLocal = je0.c.f279565a;
                aVar.c(600000L);
                ie0.a.d(wakeLock, aVar.b(), "androidx/core/app/JobIntentService$CompatWorkEnqueuer", "serviceProcessingStarted", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "(J)V");
                je0.c.f279565a.set(aVar);
                long jLongValue = ((Long) aVar.a(0)).longValue();
                je0.c.a();
                wakeLock.acquire(jLongValue);
                ie0.a.f(wakeLock, "androidx/core/app/JobIntentService$CompatWorkEnqueuer", "serviceProcessingStarted", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "(J)V");
                PowerManager.WakeLock wakeLock2 = this.f351651b;
                ie0.a.c(wakeLock2, "androidx/core/app/JobIntentService$CompatWorkEnqueuer", "serviceProcessingStarted", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                wakeLock2.release();
                ie0.a.f(wakeLock2, "androidx/core/app/JobIntentService$CompatWorkEnqueuer", "serviceProcessingStarted", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
            }
        }
    }

    @Override // s3.y
    public void c() {
        synchronized (this) {
        }
    }
}
