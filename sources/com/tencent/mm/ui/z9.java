package com.tencent.mm.ui;

import android.content.Intent;

/* loaded from: classes12.dex */
public class z9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f199311d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ot4.b f199312e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y9 f199313f;

    public z9(y9 y9Var, boolean z16, ot4.b bVar) {
        this.f199313f = y9Var;
        this.f199311d = z16;
        this.f199312e = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = y9.f199219u0;
        y9 y9Var = this.f199313f;
        boolean z17 = this.f199311d;
        if (!z16 && z17) {
            tw4.m9.a(z17, new Intent().putExtra("classname", y9Var.v()).putExtra("main_process", false));
            return;
        }
        tw4.m9.a(z17, new Intent().putExtra("classname", y9Var.v() + this.f199312e));
    }
}
