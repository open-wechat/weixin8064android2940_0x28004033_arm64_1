package qg;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;

/* loaded from: classes11.dex */
public class w implements ServiceConnection {

    /* renamed from: d */
    public final /* synthetic */ y f336690d;

    public w(y yVar) {
        this.f336690d = yVar;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f336690d.f336693b = new Messenger(iBinder);
        synchronized (this.f336690d.f336697f) {
            boolean[] zArr = this.f336690d.f336697f;
            zArr[0] = true;
            zArr.notifyAll();
        }
        vi.j.c("Matrix.WarmUpInvoker", "This remote invoker(%s) connected.", this);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.f336690d.f336693b = null;
        synchronized (this.f336690d.f336697f) {
            boolean[] zArr = this.f336690d.f336697f;
            zArr[0] = false;
            zArr.notifyAll();
        }
        vi.j.c("Matrix.WarmUpInvoker", "This remote invoker(%s) disconnected.", this);
        synchronized (this.f336690d.f336694c) {
            Bundle[] bundleArr = this.f336690d.f336694c;
            bundleArr[0] = null;
            bundleArr.notifyAll();
        }
    }
}
