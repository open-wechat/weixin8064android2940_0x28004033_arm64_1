package com.tencent.mm.sandbox.monitor;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class ExceptionMonitorService extends Service implements j {

    /* renamed from: d, reason: collision with root package name */
    public k f181802d = null;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        m2.j("MicroMsg.ExceptionMonitorService", "onCreate()", null);
        k kVar = new k(1);
        this.f181802d = kVar;
        kVar.b(this);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        m2.j("MicroMsg.ExceptionMonitorService", "onDestroy()", null);
        k kVar = this.f181802d;
        if (kVar != null) {
            ps4.d.b(kVar.hashCode(), kVar);
            k.f181811b.removeCallbacks(k.f181812c);
            k.f181813d = false;
            k.f181810a = null;
            m2.j("MicroMsg.ExceptionMonitor", "onDestroy", null);
            this.f181802d = null;
        }
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i16) throws Throwable {
        super.onStart(intent, i16);
        m2.j("MicroMsg.ExceptionMonitorService", "onStart()", null);
        k kVar = this.f181802d;
        if (kVar != null) {
            kVar.a(intent);
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i16, int i17) throws Throwable {
        m2.j("MicroMsg.ExceptionMonitorService", "onStartCommand()", null);
        k kVar = this.f181802d;
        if (kVar == null) {
            return 1;
        }
        kVar.a(intent);
        return 1;
    }
}
