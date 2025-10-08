package com.tencent.mm.plugin.report.service;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class z implements ServiceConnection {

    /* renamed from: d */
    public final /* synthetic */ a0 f148997d;

    public z(a0 a0Var) {
        this.f148997d = a0Var;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        n lVar = null;
        m2.j("MicroMsg.KVReportService", "onServiceConnected", null);
        a0 a0Var = this.f148997d;
        int i16 = m.f148956d;
        if (iBinder != null) {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.tencent.mm.plugin.report.service.IKVReport_AIDL");
            lVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof n)) ? new l(iBinder) : (n) iInterfaceQueryLocalInterface;
        }
        a0Var.getClass();
        KVReportService.f148806n = lVar;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        m2.j("MicroMsg.KVReportService", "onServiceDisconnected", null);
    }
}
