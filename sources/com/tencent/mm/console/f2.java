package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes11.dex */
public class f2 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        String stringExtra = intent.getStringExtra("name_regex");
        boolean z16 = x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        ke3.a.INSTANCE.c("<cmd><diagnostic>" + String.format("<fetch target='%s' name_regex='%s' network='any' />", ke3.b.a("\u00a7\u00a7\u00b4\u00a5\u00ec\u00b1\u00ac"), stringExtra) + "</diagnostic></cmd>");
        co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "Diag op3 triggered.", 1).show();
    }
}
