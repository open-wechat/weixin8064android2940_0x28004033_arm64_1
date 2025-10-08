package com.tencent.mm.ui.chatting;

import android.animation.ValueAnimator;

/* loaded from: classes7.dex */
public final class s9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ia f190148d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s9(ia iaVar) {
        super(0);
        this.f190148d = iaVar;
    }

    @Override // di5.a
    public Object invoke() {
        ia iaVar = this.f190148d;
        ((oh5.n) iaVar.f189624p).getValue();
        ((ValueAnimator) ((oh5.n) iaVar.f189621m).getValue()).cancel();
        int i16 = iaVar.f189617f;
        i15.a aVar = iaVar.f189616e;
        ((y9) aVar).b((int) (i16 * 0.0f), i16);
        ((y9) aVar).d();
        return oh5.f0.f319900a;
    }
}
