package gy2;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;

/* loaded from: classes9.dex */
public class g implements ServiceConnection {

    /* renamed from: d */
    public final /* synthetic */ h f257041d;

    public g(h hVar) {
        this.f257041d = hVar;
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
        h hVar = this.f257041d;
        Context context = hVar.f257042a;
        if (context == null || (serviceConnection = hVar.f257043b) == null) {
            return;
        }
        try {
            context.unbindService(serviceConnection);
        } catch (Throwable unused) {
        }
    }
}
