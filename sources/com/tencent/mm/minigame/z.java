package com.tencent.mm.minigame;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f65095d;

    public z(Activity activity) {
        this.f65095d = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Intent intent = b0.f64984c;
            kotlin.jvm.internal.o.d(intent);
            m2.j("WVA.WVAActivityDelegate", "WVA.resetContext: activity attached, [in post] start WVA.Activity again", null);
            b0.a(b0.f64982a, this.f65095d, intent, false);
        } catch (Exception e16) {
            m2.e("WVA.WVAActivityDelegate", "WVA.resetContext: startActivityImpl failed", e16);
        }
    }
}
