package sh;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import vi.j;

/* loaded from: classes11.dex */
public class c implements ServiceConnection {

    /* renamed from: d */
    public final /* synthetic */ d f356090d;

    public c(d dVar) {
        this.f356090d = dVar;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        new Thread(new b(this, iBinder)).start();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        try {
            this.f356090d.f356092h.unbindService(this);
        } catch (Throwable th6) {
            j.d("matrix.OpenglLeakPlugin", th6, "unbindService Error", new Object[0]);
        }
    }
}
