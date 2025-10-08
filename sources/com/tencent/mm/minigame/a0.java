package com.tencent.mm.minigame;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wva.hostsdk.WVAException;

/* loaded from: classes8.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Intent f64979d;

    /* renamed from: e */
    public final /* synthetic */ boolean f64980e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(Intent intent, boolean z16) {
        super(0);
        this.f64979d = intent;
        this.f64980e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        b0 b0Var = b0.f64982a;
        l31.t tVarB = b0Var.b();
        if (tVarB == null) {
            m2.s("WVA.WVAActivityDelegate", "startActivity but runtime is null", null);
        } else {
            Context contextI = tVarB.I();
            kotlin.jvm.internal.o.f(contextI, "getContext(...)");
            if (!(contextI instanceof Activity)) {
                throw new WVAException(nf5.f.f310974a, "Activity(AppBrandUI) not ready");
            }
            b0.f64984c = this.f64979d;
            b0.a(b0Var, contextI, this.f64979d, this.f64980e);
        }
        return oh5.f0.f319900a;
    }
}
