package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes2.dex */
public final class ta extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f103210d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f103211e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta(int i16, int i17) {
        super(0);
        this.f103210d = i16;
        this.f103211e = i17;
    }

    @Override // di5.a
    public Object invoke() {
        int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.f119112l8).getValue()).p()).intValue();
        if (iIntValue >= 1) {
            int i16 = this.f103211e;
            if ((iIntValue == 2 && this.f103210d == 155) || iIntValue == 3) {
                return new xm2.j7(i16);
            }
        }
        return null;
    }
}
