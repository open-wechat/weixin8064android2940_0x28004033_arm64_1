package com.tencent.luggage.sdk.jsapi.component.service;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public class c implements ek.c {
    @Override // ek.c
    public void loadLibrary(String str) {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        eo.d0.n(str);
        m2.j("MicroMsg.AppBrandCommonBinding", "hy: test loading %s using %d ms", str, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
    }
}
