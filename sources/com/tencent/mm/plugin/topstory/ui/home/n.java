package com.tencent.mm.plugin.topstory.ui.home;

import android.content.Intent;
import pp2.f5;

/* loaded from: classes9.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f165067d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f165068e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f165069f;

    public n(j jVar, String str, Intent intent) {
        this.f165069f = jVar;
        this.f165067d = str;
        this.f165068e = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f165067d;
        j jVar = this.f165069f;
        jVar.Q = j.a(jVar, str);
        ((f5) bv4.n0.c(f5.class)).getClass();
        b32.a1.f11528a.v(jVar.f165004d, this.f165068e, 16, false);
    }
}
