package com.tencent.mm.console;

import android.content.Intent;

/* loaded from: classes11.dex */
public class e2 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        ke3.a.INSTANCE.c("<cmd><diagnostic>" + String.format("<fetch target='%s' network='any' />", ke3.b.a("\u00a9\u00a5\u00b6\u00a3\u00ea\u00b6\u00a5\u00a7\u00bb")) + "</diagnostic></cmd>");
        co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "Diag op2 triggered.", 1).show();
    }
}
