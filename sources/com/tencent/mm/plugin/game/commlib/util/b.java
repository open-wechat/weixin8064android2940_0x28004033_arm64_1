package com.tencent.mm.plugin.game.commlib.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes6.dex */
public class b extends BroadcastReceiver {
    public b(a aVar) {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        if ("android.intent.action.BATTERY_OKAY".equals(intent.getAction())) {
            c.f130995a = false;
        } else if ("android.intent.action.BATTERY_LOW".equals(intent.getAction())) {
            c.f130995a = true;
        }
    }
}
