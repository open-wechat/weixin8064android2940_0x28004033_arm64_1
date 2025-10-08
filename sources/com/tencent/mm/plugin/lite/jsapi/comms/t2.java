package com.tencent.mm.plugin.lite.jsapi.comms;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes8.dex */
public class t2 implements j11.z0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f135171a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v2 f135172b;

    public t2(v2 v2Var, boolean z16) {
        this.f135172b = v2Var;
        this.f135171a = z16;
    }

    @Override // j11.z0
    public void a() {
    }

    @Override // j11.z0
    public void b() {
    }

    @Override // j11.z0
    public void c(String str) {
    }

    @Override // j11.z0
    public void d() {
        if (this.f135171a) {
            Context contextC = this.f135172b.c();
            if (contextC instanceof Activity) {
                rd5.u0 u0Var = rd5.t0.f344539d;
                s2 s2Var = new s2(this, contextC);
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                t0Var.z(s2Var, 100L, false);
            }
        }
    }

    @Override // j11.z0
    public void e(boolean z16) {
    }
}
