package com.tencent.mm.ui.chatting.component;

import wq4.rz5;

/* loaded from: classes13.dex */
public final class xh implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f188342d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rz5 f188343e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ji f188344f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f188345g;

    public xh(kotlin.jvm.internal.f0 f0Var, rz5 rz5Var, ji jiVar, long j16) {
        this.f188342d = f0Var;
        this.f188343e = rz5Var;
        this.f188344f = jiVar;
        this.f188345g = j16;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        kotlin.jvm.internal.f0 f0Var = this.f188342d;
        int i16 = f0Var.f292775d + 1;
        f0Var.f292775d = i16;
        rz5 rz5Var = this.f188343e;
        int length = rz5Var.f409460e + rz5Var.f409459d.length();
        ji jiVar = this.f188344f;
        if (i16 > length) {
            com.tencent.mm.sdk.platformtools.e4 e4Var = jiVar.f187620m;
            kotlin.jvm.internal.o.d(e4Var);
            e4Var.d();
        } else {
            hx4.v1 v1Var = jiVar.f187619i;
            if (v1Var != null) {
                v1Var.a(f0Var.f292775d, Long.valueOf(this.f188345g));
            }
        }
        return true;
    }
}
