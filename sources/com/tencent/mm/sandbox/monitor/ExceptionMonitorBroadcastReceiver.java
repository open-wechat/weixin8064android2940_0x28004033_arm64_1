package com.tencent.mm.sandbox.monitor;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import gu4.f0;

/* loaded from: classes6.dex */
public class ExceptionMonitorBroadcastReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        m2.j("MicroMsg.ExceptionMonitorBroadcastReceiver", "onReceive()", null);
        intent.setClass(context, ExceptionMonitorMMService.class);
        f0.e(intent, "sandbox", true, oq4.l.e("sandbox"));
    }
}
