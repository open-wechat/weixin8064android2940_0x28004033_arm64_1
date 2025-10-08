package com.tencent.mm.plugin.backup.bakoldlogic.bakoldmodel;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.autogen.events.BackupUSBStopActionEvent;
import com.tencent.mm.sdk.platformtools.m2;
import oq4.l;

/* loaded from: classes9.dex */
public class BakOldUSBReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            String action = intent.getAction();
            if ("MMBakchatServiceStart".equalsIgnoreCase(action)) {
                l.A(new Intent().setClassName(context, "com.tencent.mm.plugin.backup.bakoldlogic.bakoldmodel.BakOldUSBService").putExtra("url", intent.getStringExtra("url")));
            } else if ("MMBakchatServiceStop".equalsIgnoreCase(action)) {
                BackupUSBStopActionEvent backupUSBStopActionEvent = new BackupUSBStopActionEvent();
                backupUSBStopActionEvent.f51342g.f213555a = context;
                backupUSBStopActionEvent.e();
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.BakOldUSBReceiver", e16, "onReceive:", new Object[0]);
        }
    }
}
