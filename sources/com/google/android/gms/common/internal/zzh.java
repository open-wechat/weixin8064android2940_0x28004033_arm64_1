package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.eclipsesource.mmv8.Platform;
import com.google.android.gms.common.internal.GmsClientSupervisor;
import com.google.android.gms.common.stats.ConnectionTracker;
import java.util.HashMap;

/* loaded from: classes11.dex */
final class zzh extends GmsClientSupervisor implements Handler.Callback {
    private final Handler mHandler;
    private final Context zzau;
    private final HashMap<GmsClientSupervisor.ConnectionStatusConfig, zzi> zztr = new HashMap<>();
    private final ConnectionTracker zzts = ConnectionTracker.getInstance();
    private final long zztt = 5000;
    private final long zztu = 300000;

    public zzh(Context context) {
        this.zzau = context.getApplicationContext();
        this.mHandler = new Handler(context.getMainLooper(), this);
    }

    @Override // com.google.android.gms.common.internal.GmsClientSupervisor
    public final boolean bindService(GmsClientSupervisor.ConnectionStatusConfig connectionStatusConfig, ServiceConnection serviceConnection, String str) {
        boolean zIsBound;
        Preconditions.checkNotNull(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.zztr) {
            zzi zziVar = this.zztr.get(connectionStatusConfig);
            if (zziVar == null) {
                zziVar = new zzi(this, connectionStatusConfig);
                zziVar.zza(serviceConnection, str);
                zziVar.zzj(str);
                this.zztr.put(connectionStatusConfig, zziVar);
            } else {
                this.mHandler.removeMessages(0, connectionStatusConfig);
                if (zziVar.zza(serviceConnection)) {
                    String strValueOf = String.valueOf(connectionStatusConfig);
                    StringBuilder sb6 = new StringBuilder(strValueOf.length() + 81);
                    sb6.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb6.append(strValueOf);
                    throw new IllegalStateException(sb6.toString());
                }
                zziVar.zza(serviceConnection, str);
                int state = zziVar.getState();
                if (state == 1) {
                    serviceConnection.onServiceConnected(zziVar.getComponentName(), zziVar.getBinder());
                } else if (state == 2) {
                    zziVar.zzj(str);
                }
            }
            zIsBound = zziVar.isBound();
        }
        return zIsBound;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i16 = message.what;
        if (i16 == 0) {
            synchronized (this.zztr) {
                GmsClientSupervisor.ConnectionStatusConfig connectionStatusConfig = (GmsClientSupervisor.ConnectionStatusConfig) message.obj;
                zzi zziVar = this.zztr.get(connectionStatusConfig);
                if (zziVar != null && zziVar.zzcv()) {
                    if (zziVar.isBound()) {
                        zziVar.zzk("GmsClientSupervisor");
                    }
                    this.zztr.remove(connectionStatusConfig);
                }
            }
            return true;
        }
        if (i16 != 1) {
            return false;
        }
        synchronized (this.zztr) {
            GmsClientSupervisor.ConnectionStatusConfig connectionStatusConfig2 = (GmsClientSupervisor.ConnectionStatusConfig) message.obj;
            zzi zziVar2 = this.zztr.get(connectionStatusConfig2);
            if (zziVar2 != null && zziVar2.getState() == 3) {
                String strValueOf = String.valueOf(connectionStatusConfig2);
                StringBuilder sb6 = new StringBuilder(strValueOf.length() + 47);
                sb6.append("Timeout waiting for ServiceConnection callback ");
                sb6.append(strValueOf);
                Log.wtf("GmsClientSupervisor", sb6.toString(), new Exception());
                ComponentName componentName = zziVar2.getComponentName();
                if (componentName == null) {
                    componentName = connectionStatusConfig2.getComponentName();
                }
                if (componentName == null) {
                    componentName = new ComponentName(connectionStatusConfig2.getPackage(), Platform.UNKNOWN);
                }
                zziVar2.onServiceDisconnected(componentName);
            }
        }
        return true;
    }

    @Override // com.google.android.gms.common.internal.GmsClientSupervisor
    public final void resetForTesting() {
        synchronized (this.zztr) {
            for (zzi zziVar : this.zztr.values()) {
                this.mHandler.removeMessages(0, zziVar.zztx);
                if (zziVar.isBound()) {
                    zziVar.zzk("GmsClientSupervisor");
                }
            }
            this.zztr.clear();
        }
    }

    @Override // com.google.android.gms.common.internal.GmsClientSupervisor
    public final void unbindService(GmsClientSupervisor.ConnectionStatusConfig connectionStatusConfig, ServiceConnection serviceConnection, String str) {
        Preconditions.checkNotNull(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.zztr) {
            zzi zziVar = this.zztr.get(connectionStatusConfig);
            if (zziVar == null) {
                String strValueOf = String.valueOf(connectionStatusConfig);
                StringBuilder sb6 = new StringBuilder(strValueOf.length() + 50);
                sb6.append("Nonexistent connection status for service config: ");
                sb6.append(strValueOf);
                throw new IllegalStateException(sb6.toString());
            }
            if (!zziVar.zza(serviceConnection)) {
                String strValueOf2 = String.valueOf(connectionStatusConfig);
                StringBuilder sb7 = new StringBuilder(strValueOf2.length() + 76);
                sb7.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb7.append(strValueOf2);
                throw new IllegalStateException(sb7.toString());
            }
            zziVar.zzb(serviceConnection, str);
            if (zziVar.zzcv()) {
                this.mHandler.sendMessageDelayed(this.mHandler.obtainMessage(0, connectionStatusConfig), this.zztt);
            }
        }
    }
}
