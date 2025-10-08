package com.tencent.mm.console;

import android.content.Intent;

/* loaded from: classes11.dex */
public class c3 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        ke3.a.INSTANCE.c("<cmd><diagnostic><report><pthread/></report></diagnostic></cmd>");
        co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "PthreadHook report", 1).show();
    }
}
