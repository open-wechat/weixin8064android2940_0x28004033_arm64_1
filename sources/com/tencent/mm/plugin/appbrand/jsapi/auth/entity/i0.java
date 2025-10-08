package com.tencent.mm.plugin.appbrand.jsapi.auth.entity;

import android.content.Intent;

/* loaded from: classes8.dex */
public final class i0 implements ue.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f75041a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f75042b;

    public i0(m0 m0Var, int i16) {
        this.f75041a = m0Var;
        this.f75042b = i16;
    }

    @Override // ue.l
    public final boolean a(int i16, int i17, Intent intent) {
        m0 m0Var = this.f75041a;
        if (m0Var.f75060g != i16) {
            return true;
        }
        m0.d(m0Var, this.f75042b, intent);
        return true;
    }
}
