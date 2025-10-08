package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.Context;
import wq4.lm;

/* loaded from: classes7.dex */
public final class h0 implements j11.z0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ lm f169366a;

    public h0(lm lmVar) {
        this.f169366a = lmVar;
    }

    @Override // j11.z0
    public void a() {
    }

    @Override // j11.z0
    public void b() {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RealnameVerifySelectGuardianUI", "failed jump to: " + this.f169366a.f404216i + " after send msg", null);
        x xVar = RealnameVerifySelectGuardianUI.F;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        x.a(xVar, context);
    }

    @Override // j11.z0
    public void c(String str) {
    }

    @Override // j11.z0
    public void d() {
    }

    @Override // j11.z0
    public void e(boolean z16) {
    }
}
