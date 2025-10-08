package com.tencent.mm.plugin.appbrand.debugger;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes6.dex */
public final class o0 implements e {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f73395a = oh5.h.a(n0.f73378d);

    @Override // com.tencent.mm.plugin.appbrand.debugger.e
    public void a(Intent intent) {
        String stringExtra;
        if (intent == null || (stringExtra = intent.getStringExtra("url")) == null) {
            return;
        }
        ((h91.h) ((oh5.n) this.f73395a).getValue()).b(a3.f181960a, stringExtra, 1011, new Bundle(), null, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.debugger.e
    public String name() {
        return "MockScanCodeUrl";
    }
}
