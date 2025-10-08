package com.tencent.mm.plugin.setting;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.reflect.Method;
import java.util.Locale;
import js4.i;
import js4.r;

/* loaded from: classes6.dex */
public class SwitchAccountReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("switch_process_action_code_key");
        m2.j("MicroMsg.SwitchAccountReceiver", "onReceive, action %s", stringExtra);
        if (!x8.K0(stringExtra) && stringExtra.equals("action_reload_resources")) {
            String stringExtra2 = intent.getStringExtra("switch_language");
            m2.j("MicroMsg.SwitchAccountReceiver", "onReceive, language %s", stringExtra2);
            Locale localeR = k2.r(stringExtra2);
            if ("language_default".equalsIgnoreCase(stringExtra2)) {
                localeR = k2.f182306a;
                Locale.setDefault(localeR);
            }
            k2.t(context.getApplicationContext(), localeR);
            Resources resources = context.getApplicationContext().getResources();
            Context applicationContext = context.getApplicationContext();
            Method method = i.f284040f;
            a3.f181964e = i.d(resources, applicationContext, r.g(applicationContext, stringExtra2), false);
        }
    }
}
