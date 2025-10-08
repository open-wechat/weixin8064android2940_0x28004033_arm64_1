package com.tencent.mm.plugin.appbrand.jsapi.auth.entity;

import android.content.Intent;
import com.tencent.mm.ui.v9;

/* loaded from: classes8.dex */
public final class h0 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f75038d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f75039e;

    public h0(m0 m0Var, int i16) {
        this.f75038d = m0Var;
        this.f75039e = i16;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        m0 m0Var = this.f75038d;
        if (m0Var.f75060g == i16) {
            m0.d(m0Var, this.f75039e, intent);
        }
    }
}
