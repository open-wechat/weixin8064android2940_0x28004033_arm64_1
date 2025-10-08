package com.tencent.mm.plugin.appbrand.jsapi.contact;

import android.content.Intent;

/* loaded from: classes8.dex */
public class g0 implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ h0 f75828a;

    public g0(h0 h0Var) {
        this.f75828a = h0Var;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        h0 h0Var = this.f75828a;
        if (i16 != h0Var.f75837g.f75869y) {
            return false;
        }
        m0 m0Var = h0Var.f75836f;
        if (m0Var != null) {
            ((f0) m0Var).a(true, "ok", intent);
        }
        h0Var.f75834d.r();
        return true;
    }
}
