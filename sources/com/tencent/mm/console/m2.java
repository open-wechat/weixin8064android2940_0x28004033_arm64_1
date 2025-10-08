package com.tencent.mm.console;

import android.content.Context;
import android.content.Intent;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.sdk.platformtools.v9;
import java.util.Locale;

/* loaded from: classes11.dex */
public class m2 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        String lowerCase;
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Environment denied: not coolassist or monkey env", null);
            return;
        }
        int intExtra = intent.getIntExtra("delay", -1);
        int intExtra2 = intent.getIntExtra("times", -1);
        String stringExtra = intent.getStringExtra("crash_type");
        String stringExtra2 = intent.getStringExtra("process");
        String stringExtra3 = intent.getStringExtra("base_tinker_id");
        if (intExtra == -1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "#RECOVERY_EXERCISE invalid delay", null);
            return;
        }
        if (intExtra2 == -1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "#RECOVERY_EXERCISE invalid times", null);
            return;
        }
        if (stringExtra == null) {
            lowerCase = "random";
        } else {
            if (!dr4.a.a(stringExtra.toLowerCase(Locale.getDefault()))) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "#RECOVERY_EXERCISE invalid crash type = %s", stringExtra);
                return;
            }
            lowerCase = stringExtra.toLowerCase(Locale.getDefault());
        }
        String lowerCase2 = FlattProperty.PROC_MM;
        if (stringExtra2 != null) {
            String lowerCase3 = stringExtra2.toLowerCase(Locale.getDefault());
            if (!(FlattProperty.PROC_MM.equals(lowerCase3) || FlattProperty.PROC_PUSH.equals(lowerCase3))) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "#RECOVERY_EXERCISE invalid process = %s", stringExtra2);
                return;
            }
            lowerCase2 = stringExtra2.toLowerCase(Locale.getDefault());
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "#RECOVERY_EXERCISE, crash type = %s, delay = %s, times = %s, process = %s, baseTinkerId = %s", lowerCase, Integer.valueOf(intExtra), Integer.valueOf(intExtra2), lowerCase2, stringExtra3);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        hr4.w wVar = new hr4.w(context, "recovery_exercise");
        wVar.e();
        wVar.g("exercise_flags", 4);
        wVar.h();
        hr4.w wVar2 = new hr4.w(context, "recovery_exercise");
        wVar2.e();
        wVar2.g("exercise_delay", intExtra);
        wVar2.h();
        hr4.m.a(context, intExtra2);
        hr4.w wVar3 = new hr4.w(context, "recovery_exercise");
        wVar3.e();
        wVar3.d();
        wVar3.f264627c.putString("exercise_crash_type", lowerCase);
        wVar3.h();
        hr4.w wVar4 = new hr4.w(context, "recovery_exercise");
        wVar4.e();
        wVar4.d();
        wVar4.f264627c.putString("exercise_process", lowerCase2);
        wVar4.h();
        hr4.w wVar5 = new hr4.w(context, "recovery_exercise");
        wVar5.e();
        wVar5.d();
        wVar5.f264627c.putString("exercise_base_tinker_id", stringExtra3);
        wVar5.h();
    }
}
