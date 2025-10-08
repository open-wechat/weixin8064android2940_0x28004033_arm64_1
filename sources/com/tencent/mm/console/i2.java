package com.tencent.mm.console;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.v9;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class i2 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Environment denied: not coolassist or monkey env", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "#RECOVERY_LAUNCH_UI", null);
        Intent className = new Intent().setClassName(com.tencent.mm.sdk.platformtools.a3.f181960a, "com.tencent.mm.recovery.ui.RecoveryUI");
        className.addFlags(268435456);
        className.putExtra("extra_crash_count", 3);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(className);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/console/Shell$37", "exec", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/console/Shell$37", "exec", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
