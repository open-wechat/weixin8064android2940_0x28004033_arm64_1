package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.v9;

/* loaded from: classes6.dex */
public class w1 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Environment denied: not coolassist or monkey env", null);
        } else {
            ((com.tencent.mm.feature.performance.w1) ((c70.a3) bv4.n0.c(c70.a3.class))).getClass();
            com.tencent.mm.sdk.platformtools.r4.H("diagnostic_storage").C("KEY_ENABLE_HOOK_TOAST", false);
        }
    }
}
