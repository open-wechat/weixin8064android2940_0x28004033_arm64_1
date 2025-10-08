package com.tencent.mm.sandbox.monitor;

import android.content.Intent;
import android.os.IBinder;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.service.MMService;

/* loaded from: classes11.dex */
public class ExceptionMonitorMMService extends MMService implements j {

    /* renamed from: i, reason: collision with root package name */
    public k f181801i = null;

    @Override // com.tencent.mm.service.MMService
    public String b() {
        return "MicroMsg.ExceptionMonitorMMService";
    }

    @Override // com.tencent.mm.service.MMService
    public IBinder c(Intent intent) {
        return null;
    }

    @Override // com.tencent.mm.service.MMService
    public void d() {
        super.d();
        m2.j("MicroMsg.ExceptionMonitorMMService", "onCreate()", null);
        k kVar = new k(2);
        this.f181801i = kVar;
        kVar.b(this);
    }

    @Override // com.tencent.mm.service.MMService
    public void e() {
        super.e();
        m2.j("MicroMsg.ExceptionMonitorMMService", "onDestroy()", null);
        k kVar = this.f181801i;
        if (kVar != null) {
            ps4.d.b(kVar.hashCode(), kVar);
            k.f181811b.removeCallbacks(k.f181812c);
            k.f181813d = false;
            k.f181810a = null;
            m2.j("MicroMsg.ExceptionMonitor", "onDestroy", null);
            this.f181801i = null;
        }
    }

    @Override // com.tencent.mm.service.MMService
    public void f(Intent intent, int i16) throws Throwable {
        super.f(intent, i16);
        m2.j("MicroMsg.ExceptionMonitorMMService", "onStart()", null);
        k kVar = this.f181801i;
        if (kVar == null || kVar == null) {
            return;
        }
        kVar.a(intent);
    }

    @Override // com.tencent.mm.service.MMService
    public int g(Intent intent, int i16, int i17) throws Throwable {
        m2.j("MicroMsg.ExceptionMonitorMMService", "onStartCommand()", null);
        k kVar = this.f181801i;
        if (kVar == null || kVar == null) {
            return 1;
        }
        kVar.a(intent);
        return 1;
    }
}
