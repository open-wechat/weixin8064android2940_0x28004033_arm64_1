package com.tencent.mm.plugin.exdevice.ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes10.dex */
public class i extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ExdeviceAddDataSourceUI f93954a;

    public i(ExdeviceAddDataSourceUI exdeviceAddDataSourceUI) {
        this.f93954a = exdeviceAddDataSourceUI;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceAddDataSourceUI", "Receive action broadcast failed...", null);
            return;
        }
        String action = intent.getAction();
        boolean zEquals = "android.bluetooth.adapter.action.STATE_CHANGED".equals(action);
        ExdeviceAddDataSourceUI exdeviceAddDataSourceUI = this.f93954a;
        if (zEquals) {
            if (intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE) == 12) {
                if (ej1.a.e()) {
                    exdeviceAddDataSourceUI.runOnUiThread(new e(this));
                    if (!exdeviceAddDataSourceUI.f93628p || com.tencent.mm.sdk.platformtools.l2.a()) {
                        com.tencent.mm.plugin.exdevice.model.l3.ga().f();
                    }
                }
            } else if (intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE) == 10 && !ej1.a.e()) {
                exdeviceAddDataSourceUI.runOnUiThread(new f(this));
                com.tencent.mm.plugin.exdevice.model.l3.ma().e();
            }
        }
        if (exdeviceAddDataSourceUI.f93628p && "android.location.MODE_CHANGED".equals(action)) {
            if (!com.tencent.mm.sdk.platformtools.l2.a()) {
                exdeviceAddDataSourceUI.runOnUiThread(new h(this));
                com.tencent.mm.plugin.exdevice.model.l3.ma().e();
            } else {
                exdeviceAddDataSourceUI.runOnUiThread(new g(this));
                if (ej1.a.e()) {
                    com.tencent.mm.plugin.exdevice.model.l3.ga().f();
                }
            }
        }
    }
}
