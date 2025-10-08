package hr4;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* loaded from: classes11.dex */
public class f implements ServiceConnection {
    public f(g gVar) {
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        o0.a(4, "MicroMsg.recovery.callback", "onServiceConnected");
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        o0.a(4, "MicroMsg.recovery.callback", "onServiceDisconnected");
    }
}
