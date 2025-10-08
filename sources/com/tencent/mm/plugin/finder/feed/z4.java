package com.tencent.mm.plugin.finder.feed;

import wq4.mt0;

/* loaded from: classes2.dex */
public final class z4 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f105359d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4(b7 b7Var) {
        super(4);
        this.f105359d = b7Var;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        mt0 mt0Var = (mt0) obj4;
        if (iIntValue == 0 && iIntValue2 == 0) {
            b7.s(this.f105359d, mt0Var);
        }
        return oh5.f0.f319900a;
    }
}
