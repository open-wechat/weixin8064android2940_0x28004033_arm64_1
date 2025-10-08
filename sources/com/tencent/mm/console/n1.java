package com.tencent.mm.console;

import android.content.Intent;

/* loaded from: classes8.dex */
public class n1 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        Runtime.getRuntime().gc();
        co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "trigger gc...", 0).show();
        ((rd5.t0) rd5.t0.f344539d).j(new m1(this), 500L);
    }
}
