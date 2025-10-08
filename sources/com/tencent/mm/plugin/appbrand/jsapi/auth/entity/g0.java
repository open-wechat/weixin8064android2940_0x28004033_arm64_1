package com.tencent.mm.plugin.appbrand.jsapi.auth.entity;

import android.content.Intent;

/* loaded from: classes8.dex */
public final class g0 implements ue.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f75037a;

    public g0(m0 m0Var) {
        this.f75037a = m0Var;
    }

    @Override // ue.l
    public final boolean a(int i16, int i17, Intent intent) {
        m0 m0Var = this.f75037a;
        if (m0Var.f75060g != i16) {
            return false;
        }
        m0.c(m0Var, intent);
        return true;
    }
}
