package com.tencent.mm.plugin.game.model.silent_download;

import android.content.Intent;
import android.content.IntentFilter;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public abstract class b {
    public static a a() {
        Intent intentRegisterReceiver = a3.f181960a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        a aVar = new a();
        if (intentRegisterReceiver != null) {
            try {
                int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
                aVar.f132007a = intExtra == 2 || intExtra == 5;
                aVar.f132008b = intentRegisterReceiver.getIntExtra(oa.b.LEVEL, -1) / intentRegisterReceiver.getIntExtra("scale", -1);
            } catch (Exception e16) {
                m2.e("MicroMsg.BatteryHelper", "err:%s", e16.getMessage());
            }
        }
        return aVar;
    }
}
