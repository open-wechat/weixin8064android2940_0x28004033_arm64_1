package com.tencent.mm.plugin.appbrand.jsapi.contact;

import android.content.Intent;

/* loaded from: classes8.dex */
public class k0 implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ l0 f75847a;

    public k0(l0 l0Var) {
        this.f75847a = l0Var;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        l0 l0Var = this.f75847a;
        if (i16 != l0Var.f75852g.f75869y) {
            return false;
        }
        m0 m0Var = l0Var.f75851f;
        if (m0Var != null) {
            ((f0) m0Var).a(true, "ok", intent);
        }
        l0Var.f75849d.r();
        return true;
    }
}
