package com.tencent.mm.ui.chatting;

import android.animation.ValueAnimator;

/* loaded from: classes7.dex */
public final class v9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ia f190253d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v9(ia iaVar) {
        super(0);
        this.f190253d = iaVar;
    }

    @Override // di5.a
    public Object invoke() {
        ia iaVar = this.f190253d;
        ((y9) iaVar.f189616e).e();
        ((ValueAnimator) ((oh5.n) iaVar.f189620i).getValue()).start();
        return oh5.f0.f319900a;
    }
}
