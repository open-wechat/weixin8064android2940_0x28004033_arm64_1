package nh;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import yg.c3;
import yg.x2;

/* loaded from: classes11.dex */
public final /* synthetic */ class w0$$h implements dh.u0 {
    @Override // dh.u0
    public final Object apply(Object obj) {
        Intent intentRegisterReceiver;
        c3 c3Var = (c3) obj;
        SystemClock.uptimeMillis();
        x2 x2VarB = x2.b(-1L);
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        try {
            intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        } catch (Exception e16) {
            vi.j.f("MicroMsg.BatteryCurrentSnapshot", "get ACTION_BATTERY_CHANGED failed: " + e16.getMessage(), new Object[0]);
            intentRegisterReceiver = null;
        }
        if (intentRegisterReceiver != null) {
            x2VarB = x2.b(Long.valueOf(intentRegisterReceiver.getIntExtra("voltage", -1)));
        }
        long jLongValue = ((Long) x2VarB.f436542a).longValue();
        m2.j("MicroMsg.battery.MMCompositeMonitors", "onSampling " + c3Var.f436336g + " " + c3Var.f436330a + ", val = " + jLongValue, null);
        return Long.valueOf(jLongValue);
    }
}
