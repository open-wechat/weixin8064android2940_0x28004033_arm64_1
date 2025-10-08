package com.tencent.mm.ui.chatting;

import android.animation.ValueAnimator;

/* loaded from: classes7.dex */
public final class u9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ia f190232d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u9(ia iaVar) {
        super(0);
        this.f190232d = iaVar;
    }

    @Override // di5.a
    public Object invoke() {
        ia iaVar = this.f190232d;
        ((oh5.n) iaVar.f189622n).getValue();
        ((ValueAnimator) ((oh5.n) iaVar.f189620i).getValue()).cancel();
        int i16 = iaVar.f189617f;
        i15.a aVar = iaVar.f189616e;
        ((y9) aVar).b((int) (i16 * 1.0f), i16);
        ((y9) aVar).a();
        return oh5.f0.f319900a;
    }
}
