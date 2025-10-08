package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.v9;

/* loaded from: classes6.dex */
public class k2 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Environment denied: not coolassist or monkey env", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "#RECOVERY_EXERCISE_STOP", null);
            dr4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        }
    }
}
