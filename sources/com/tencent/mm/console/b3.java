package com.tencent.mm.console;

import android.content.Intent;

/* loaded from: classes11.dex */
public class b3 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        ke3.a.INSTANCE.c("<cmd><diagnostic><PthreadHook enable='1' source='push' multiprocess='0' duration='24' hook='.*\\.so$' force='1' thread='.*'/></diagnostic></cmd>");
        co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "PthreadHook enable", 1).show();
    }
}
