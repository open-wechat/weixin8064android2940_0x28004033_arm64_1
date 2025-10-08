package com.tencent.mm.booter;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes.dex */
public class d0 implements g0 {
    @Override // com.tencent.mm.booter.g0
    public void a(Context context, Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SandBoxProcessReceiver", "onReceive", null);
        x3.i(new c0(this), 5000L);
    }
}
