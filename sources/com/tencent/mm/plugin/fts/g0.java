package com.tencent.mm.plugin.fts;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class g0 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f129211a;

    public g0(d0 d0Var) {
        this.f129211a = d0Var;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || intent.getAction() == null) {
            return;
        }
        m2.j("MicroMsg.FTS.PluginFTS", "*** Charging notified: " + intent.getAction(), null);
        boolean zEquals = intent.getAction().equals("android.intent.action.ACTION_POWER_CONNECTED");
        d0 d0Var = this.f129211a;
        if (zEquals) {
            d0Var.f129188i = true;
        } else if (intent.getAction().equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
            d0Var.f129188i = false;
        }
    }
}
