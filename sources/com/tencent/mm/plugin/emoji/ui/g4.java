package com.tencent.mm.plugin.emoji.ui;

import android.content.Intent;

/* loaded from: classes9.dex */
public final /* synthetic */ class g4 extends kotlin.jvm.internal.m implements di5.q {
    public g4(Object obj) {
        super(3, obj, mu1.b0.class, "onActivityResult", "onActivityResult(IILandroid/content/Intent;)V", 0);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        ((mu1.b0) this.receiver).a(((Number) obj).intValue(), ((Number) obj2).intValue(), (Intent) obj3);
        return oh5.f0.f319900a;
    }
}
