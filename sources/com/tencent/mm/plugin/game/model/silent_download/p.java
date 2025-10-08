package com.tencent.mm.plugin.game.model.silent_download;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes9.dex */
public class p extends BroadcastReceiver {
    public p(o oVar) {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (!j1.a() || rg0.m.s()) {
            m2.e("MicroMsg.GameSilentDownloadListener", "acc has not ready", null);
            return;
        }
        if (intent == null) {
            return;
        }
        boolean zEquals = "android.intent.action.BATTERY_OKAY".equals(intent.getAction());
        c0 c0Var = b0.f132011a;
        if (zEquals) {
            m2.j("MicroMsg.GameSilentDownloadListener", "batteryChange: ACTION_BATTERY_OKAY, checkDownload", null);
            vu2.c.b().a("game_silent_download", new x(c0Var, true));
        } else if ("android.intent.action.BATTERY_LOW".equals(intent.getAction())) {
            m2.j("MicroMsg.GameSilentDownloadListener", "batteryChange: ACTION_BATTERY_LOW, pauseDownload", null);
            c0Var.c();
        }
    }
}
