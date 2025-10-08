package com.tencent.mm.plugin.appbrand.jsapi.contact;

import android.content.Intent;

/* loaded from: classes8.dex */
public class z implements ue.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0 f75903a;

    public z(a0 a0Var) {
        this.f75903a = a0Var;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        a0 a0Var = this.f75903a;
        if (i16 != a0Var.f75786h.f75816r) {
            return false;
        }
        b0 b0Var = a0Var.f75785g;
        if (b0Var != null) {
            ((w) b0Var).a(true, "ok", intent);
        }
        a0Var.f75782d.r();
        return true;
    }
}
