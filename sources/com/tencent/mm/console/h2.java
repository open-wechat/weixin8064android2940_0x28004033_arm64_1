package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes11.dex */
public class h2 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        String stringExtra = intent.getStringExtra("process");
        boolean z16 = x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        ke3.a.INSTANCE.c("<cmd><diagnostic>" + String.format("<fetch target='%s' process='%s' network='any' />", ke3.b.a("\u00b4\u00ad\u00a0\u00b2\u00b0"), stringExtra) + "</diagnostic></cmd>");
        co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "Diag op5 triggered.", 1).show();
    }
}
