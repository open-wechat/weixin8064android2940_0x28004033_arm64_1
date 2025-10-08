package com.tencent.matrix.resource;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.os.Process;

/* loaded from: classes8.dex */
public final class e extends k {

    /* renamed from: d, reason: collision with root package name */
    public final Context f34353d;

    /* renamed from: e, reason: collision with root package name */
    public final PowerManager.WakeLock f34354e;

    /* renamed from: f, reason: collision with root package name */
    public final PowerManager.WakeLock f34355f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f34356g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f34357h;

    public e(Context context, ComponentName componentName) {
        super(componentName);
        Context applicationContext = context.getApplicationContext();
        this.f34353d = applicationContext;
        if (applicationContext.checkPermission("android.permission.WAKE_LOCK", Process.myPid(), Process.myUid()) != 0) {
            vi.j.f("Matrix.JobIntentService", "it would be better to grant WAKE_LOCK permission to your app so that tinker can use WakeLock to keep system awake.", new Object[0]);
            this.f34355f = null;
            this.f34354e = null;
            return;
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
        this.f34354e = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
        PowerManager.WakeLock wakeLockNewWakeLock2 = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
        this.f34355f = wakeLockNewWakeLock2;
        wakeLockNewWakeLock2.setReferenceCounted(false);
    }

    @Override // com.tencent.matrix.resource.k
    public void a(Intent intent) {
        PowerManager.WakeLock wakeLock;
        Intent intent2 = new Intent(intent);
        intent2.setComponent(this.f34368a);
        try {
            if (this.f34353d.startService(intent2) != null) {
                synchronized (this) {
                    if (!this.f34356g) {
                        this.f34356g = true;
                        if (!this.f34357h && (wakeLock = this.f34354e) != null) {
                            je0.a aVar = new je0.a();
                            ThreadLocal threadLocal = je0.c.f279565a;
                            aVar.c(60000L);
                            ie0.a.d(wakeLock, aVar.b(), "com/tencent/matrix/resource/MatrixJobIntentService$CompatWorkEnqueuer", "enqueueWork", "(Landroid/content/Intent;)V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "(J)V");
                            je0.c.f279565a.set(aVar);
                            long jLongValue = ((Long) aVar.a(0)).longValue();
                            je0.c.a();
                            wakeLock.acquire(jLongValue);
                            ie0.a.f(wakeLock, "com/tencent/matrix/resource/MatrixJobIntentService$CompatWorkEnqueuer", "enqueueWork", "(Landroid/content/Intent;)V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "(J)V");
                        }
                    }
                }
            }
        } catch (Throwable th6) {
            vi.j.d("Matrix.JobIntentService", th6, "Exception occurred.", new Object[0]);
        }
    }

    @Override // com.tencent.matrix.resource.k
    public void c() {
        PowerManager.WakeLock wakeLock;
        synchronized (this) {
            if (this.f34357h) {
                if (this.f34356g && (wakeLock = this.f34354e) != null) {
                    je0.a aVar = new je0.a();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    aVar.c(60000L);
                    ie0.a.d(wakeLock, aVar.b(), "com/tencent/matrix/resource/MatrixJobIntentService$CompatWorkEnqueuer", "serviceProcessingFinished", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "(J)V");
                    je0.c.f279565a.set(aVar);
                    long jLongValue = ((Long) aVar.a(0)).longValue();
                    je0.c.a();
                    wakeLock.acquire(jLongValue);
                    ie0.a.f(wakeLock, "com/tencent/matrix/resource/MatrixJobIntentService$CompatWorkEnqueuer", "serviceProcessingFinished", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "(J)V");
                }
                this.f34357h = false;
                PowerManager.WakeLock wakeLock2 = this.f34355f;
                if (wakeLock2 != null) {
                    ie0.a.c(wakeLock2, "com/tencent/matrix/resource/MatrixJobIntentService$CompatWorkEnqueuer", "serviceProcessingFinished", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                    wakeLock2.release();
                    ie0.a.f(wakeLock2, "com/tencent/matrix/resource/MatrixJobIntentService$CompatWorkEnqueuer", "serviceProcessingFinished", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                }
            }
        }
    }

    @Override // com.tencent.matrix.resource.k
    public void d() {
        synchronized (this) {
            if (!this.f34357h) {
                this.f34357h = true;
                PowerManager.WakeLock wakeLock = this.f34355f;
                if (wakeLock != null) {
                    je0.a aVar = new je0.a();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    aVar.c(600000L);
                    ie0.a.d(wakeLock, aVar.b(), "com/tencent/matrix/resource/MatrixJobIntentService$CompatWorkEnqueuer", "serviceProcessingStarted", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "(J)V");
                    je0.c.f279565a.set(aVar);
                    long jLongValue = ((Long) aVar.a(0)).longValue();
                    je0.c.a();
                    wakeLock.acquire(jLongValue);
                    ie0.a.f(wakeLock, "com/tencent/matrix/resource/MatrixJobIntentService$CompatWorkEnqueuer", "serviceProcessingStarted", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "(J)V");
                }
                PowerManager.WakeLock wakeLock2 = this.f34354e;
                if (wakeLock2 != null) {
                    ie0.a.c(wakeLock2, "com/tencent/matrix/resource/MatrixJobIntentService$CompatWorkEnqueuer", "serviceProcessingStarted", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                    wakeLock2.release();
                    ie0.a.f(wakeLock2, "com/tencent/matrix/resource/MatrixJobIntentService$CompatWorkEnqueuer", "serviceProcessingStarted", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                }
            }
        }
    }

    @Override // com.tencent.matrix.resource.k
    public void e() {
        synchronized (this) {
            this.f34356g = false;
        }
    }
}
