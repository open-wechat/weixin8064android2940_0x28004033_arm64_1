package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.content.Intent;

/* loaded from: classes6.dex */
public class l0 implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ m0 f78271a;

    public l0(m0 m0Var) {
        this.f78271a = m0Var;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        m0 m0Var = this.f78271a;
        if (m0Var.f78283h.f78303i.f78305g != i16) {
            return false;
        }
        m0Var.f78280e.mmOnActivityResult(i16, i17, intent);
        return true;
    }
}
