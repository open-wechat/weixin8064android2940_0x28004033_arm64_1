package com.tencent.matrix.manager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nh.d0;
import oa.b;
import oh5.l;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/matrix/manager/BatteryLifecycleMonitorKt$watchBatteryChanged$receiver$1", "Landroid/content/BroadcastReceiver;", "plugin-report_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class BatteryLifecycleMonitorKt$watchBatteryChanged$receiver$1 extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        l lVar = d0.f311234a;
        int i16 = -1;
        if (intent != null) {
            int intExtra = intent.getIntExtra(b.LEVEL, -1);
            int intExtra2 = intent.getIntExtra("scale", -1);
            if (intExtra2 > 0) {
                i16 = (intExtra * 100) / intExtra2;
            }
        }
        boolean z16 = false;
        if (i16 >= 0 && i16 < 1001) {
            z16 = true;
        }
        if (z16) {
            l lVar2 = d0.f311234a;
            if (lVar2 != null) {
                o.d(lVar2);
                if (i16 == ((Number) lVar2.f319907d).intValue()) {
                    return;
                }
            }
            d0.f311234a = new l(Integer.valueOf(i16), Long.valueOf(System.currentTimeMillis()));
        }
    }
}
