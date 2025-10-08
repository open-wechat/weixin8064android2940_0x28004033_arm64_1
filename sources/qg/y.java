package qg;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Messenger;

/* loaded from: classes11.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public volatile Messenger f336692a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Messenger f336693b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle[] f336694c = {null};

    /* renamed from: d, reason: collision with root package name */
    public final HandlerThread[] f336695d = {null};

    /* renamed from: e, reason: collision with root package name */
    public final ServiceConnection f336696e = new w(this);

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f336697f = {false};

    public void a(Context context) {
        try {
            context.unbindService(this.f336696e);
        } catch (Throwable th6) {
            vi.j.d("Matrix.WarmUpInvoker", th6, "", new Object[0]);
        }
        vi.j.c("Matrix.WarmUpInvoker", "Start disconnecting to remote. (%s)", Integer.valueOf(hashCode()));
        synchronized (this.f336695d) {
            HandlerThread handlerThread = this.f336695d[0];
            if (handlerThread != null) {
                handlerThread.quitSafely();
                this.f336695d[0] = null;
            }
        }
        synchronized (this.f336694c) {
            Bundle[] bundleArr = this.f336694c;
            bundleArr[0] = null;
            bundleArr.notifyAll();
        }
    }
}
