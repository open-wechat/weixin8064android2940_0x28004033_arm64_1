package com.tencent.mm.feature.finder.live;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import qb2.ud;

/* loaded from: classes6.dex */
public final class s1 extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        ((rd5.t0) rd5.t0.f344539d).h(new ud(intent), "Finder.LiveExceptionMonitor");
    }
}
