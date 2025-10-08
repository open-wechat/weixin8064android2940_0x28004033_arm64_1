package com.tencent.mm.plugin.appbrand.task;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes8.dex */
public final class h implements ServiceConnection {
    public final void a(String str) {
        try {
            a3.f181960a.unbindService(this);
        } catch (Exception unused) {
        }
    }

    @Override // android.content.ServiceConnection
    public void onBindingDied(ComponentName componentName) {
        a("onBindingDied");
    }

    @Override // android.content.ServiceConnection
    public void onNullBinding(ComponentName componentName) {
        a("onNullBinding");
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        rb1.c aVar;
        int i16 = rb1.b.f343927d;
        if (iBinder == null) {
            aVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.tencent.mm.plugin.appbrand.preloading.IAppBrandProgressTriggerCall");
            aVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof rb1.c)) ? new rb1.a(iBinder) : (rb1.c) iInterfaceQueryLocalInterface;
        }
        if (aVar != null) {
            try {
                aVar.x3(2);
            } catch (Exception unused) {
            } catch (Throwable th6) {
                a("onServiceConnected");
                throw th6;
            }
            a("onServiceConnected");
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        a("onServiceDisconnected");
    }
}
