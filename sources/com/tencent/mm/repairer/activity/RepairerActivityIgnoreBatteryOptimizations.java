package com.tencent.mm.repairer.activity;

import android.content.Context;
import android.os.PowerManager;
import com.tencent.mm.repairer.group.RepairerGroupMatrix;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ur4.b;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/activity/RepairerActivityIgnoreBatteryOptimizations;", "Lur4/b;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RepairerActivityIgnoreBatteryOptimizations extends b {
    @Override // ur4.g
    public String b() {
        return "RepairerActivity_IgnoreBatteryOptimizations";
    }

    @Override // ur4.g
    public String c() {
        Context context = a3.f181960a;
        o.d(context);
        Object systemService = context.getSystemService("power");
        o.e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        return "\u5f00\u542f\u4e3b\u8fdb\u7a0b\u56de\u6536\uff08" + (((PowerManager) systemService).isIgnoringBatteryOptimizations(context.getPackageName()) ? "\u5df2\u5f00\u542f" : "\u672a\u5f00\u542f\uff0c\u70b9\u51fb\u5f00\u542f") + '\uff09';
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupMatrix.class;
    }

    @Override // ur4.b
    public String g() {
        return "com.tencent.mm.matrix.battery.debug.IgnoreBatteryOptimizationTrampoline";
    }
}
