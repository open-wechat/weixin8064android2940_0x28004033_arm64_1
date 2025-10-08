package we5;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;

/* loaded from: classes9.dex */
public class a implements ServiceConnection {

    /* renamed from: d */
    public final /* synthetic */ b f391529d;

    public a(b bVar) {
        this.f391529d = bVar;
    }

    @Override // android.content.ServiceConnection
    public void onBindingDied(ComponentName componentName) {
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        ServiceConnection serviceConnection;
        b bVar = this.f391529d;
        Context context = bVar.f391530a;
        if (context == null || (serviceConnection = bVar.f391531b) == null) {
            return;
        }
        try {
            context.unbindService(serviceConnection);
        } catch (Throwable unused) {
        }
    }
}
