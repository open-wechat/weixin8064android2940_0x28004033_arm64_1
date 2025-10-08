package com.tencent.mm.feature.performance.scheduler;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class v extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        kotlin.jvm.internal.o.d(intent);
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != -2128145023) {
                if (iHashCode == -1454123155 && action.equals("android.intent.action.SCREEN_ON")) {
                    x xVar = y.f63775h;
                    ArrayList arrayList = y.f63776i;
                    String action2 = intent.getAction();
                    kotlin.jvm.internal.o.d(action2);
                    x.a(xVar, arrayList, true, action2);
                }
            } else if (action.equals("android.intent.action.SCREEN_OFF")) {
                x xVar2 = y.f63775h;
                ArrayList arrayList2 = y.f63776i;
                String action3 = intent.getAction();
                kotlin.jvm.internal.o.d(action3);
                x.a(xVar2, arrayList2, false, action3);
            }
        }
        d.a(String.valueOf(intent.getAction()));
    }
}
