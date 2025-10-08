package com.tencent.mm.booter;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;

@Deprecated
/* loaded from: classes4.dex */
public class InstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String stringExtra;
        if (context == null || intent == null) {
            return;
        }
        String action = intent.getAction();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.InstallReceiver", "action:[%s]", action);
        if (x8.K0(action) || !action.equals("com.android.vending.INSTALL_REFERRER")) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.InstallReceiver", "action is null or nil, or not the installed action", null);
            return;
        }
        try {
            stringExtra = intent.getStringExtra("referrer");
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.InstallReceiver", "%s", c4.c(e16));
            stringExtra = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.InstallReceiver", "get referer:[%s]", stringExtra);
        if (x8.K0(stringExtra)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.InstallReceiver", "get referer is null or nil", null);
        } else {
            context.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0).edit().putString("installreferer", stringExtra).commit();
        }
    }
}
