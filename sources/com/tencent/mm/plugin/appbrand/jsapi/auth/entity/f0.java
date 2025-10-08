package com.tencent.mm.plugin.appbrand.jsapi.auth.entity;

import android.content.Intent;
import com.tencent.mm.ui.v9;

/* loaded from: classes8.dex */
public final class f0 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f75034d;

    public f0(m0 m0Var) {
        this.f75034d = m0Var;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        m0 m0Var = this.f75034d;
        if (m0Var.f75060g == i16) {
            m0.c(m0Var, intent);
        }
    }
}
