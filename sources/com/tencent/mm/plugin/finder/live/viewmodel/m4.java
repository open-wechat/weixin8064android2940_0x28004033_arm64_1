package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.Intent;
import android.os.Bundle;

/* loaded from: classes.dex */
public final class m4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f110796d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w4 f110797e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m4(Intent intent, w4 w4Var) {
        super(0);
        this.f110796d = intent;
        this.f110797e = w4Var;
    }

    @Override // di5.a
    public Object invoke() {
        Intent intent = this.f110796d;
        String stringExtra = intent != null ? intent.getStringExtra("KEY_PARAMS_DO_ACTION_PARAMS") : null;
        w4 w4Var = this.f110797e;
        w4Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j(w4Var.f111015m, "[clickGame] param = " + stringExtra, null);
        aj0.b bVar = aj0.b.f3820u2;
        Bundle bundle = new Bundle();
        if (stringExtra != null) {
            bundle.putString("KEY_PARAMS_DO_ACTION_PARAMS", stringExtra);
        }
        w4Var.L3(bVar, bundle);
        return oh5.f0.f319900a;
    }
}
