package com.tencent.mm.matrix.strategy;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.app.z;
import com.tencent.mm.matrix.e0;
import com.tencent.mm.sdk.platformtools.a3;
import vi.j;

/* loaded from: classes11.dex */
public class MatrixStrategyNotifyBroadcast extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static final String f64836a = a3.f181961b + ".matrix.strategynotify";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            j.b("Matrix.StrategyNotifyBroadcast", "MatrixStrategyNotifyBroadcast intent == null", new Object[0]);
            return;
        }
        j.c("Matrix.StrategyNotifyBroadcast", "receive MatrixStrategyNotifyBroadcast, process: %s, strategy:%s action:%s", z.f51272c, null, intent.getAction());
        e0.a(context, intent);
    }
}
