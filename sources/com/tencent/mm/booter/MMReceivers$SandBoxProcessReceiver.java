package com.tencent.mm.booter;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes7.dex */
public class MMReceivers$SandBoxProcessReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static g0 f60347a;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        g0 g0Var = f60347a;
        if (g0Var != null) {
            g0Var.a(context, intent);
        }
    }
}
