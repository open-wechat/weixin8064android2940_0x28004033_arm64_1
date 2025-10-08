package com.tencent.mm.plugin.emoji.sync;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import rd5.t0;

/* loaded from: classes10.dex */
public final class j extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ k f92258a;

    public j(k kVar) {
        this.f92258a = kVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        ((t0) t0.f344539d).g(new i(this, context));
    }
}
