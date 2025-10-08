package com.tencent.mm.ui;

import android.content.SharedPreferences;

/* loaded from: classes9.dex */
public class ce implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ je f186461d;

    public ce(je jeVar) {
        this.f186461d = jeVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).getClass();
        SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("UpdaterConfigSharedPreferences", 0);
        kotlin.jvm.internal.o.f(sharedPreferences, "getSharedPreferences(...)");
        if (sharedPreferences.getInt("RedDotBottomTab", 0) == 1) {
            ((rd5.t0) rd5.t0.f344539d).B(new be(this));
        }
    }
}
