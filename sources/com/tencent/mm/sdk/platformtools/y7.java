package com.tencent.mm.sdk.platformtools;

import java.util.Set;

/* loaded from: classes.dex */
public final class y7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Set f182615d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y7(Set set) {
        super(1);
        this.f182615d = set;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f182615d.add(it);
        return oh5.f0.f319900a;
    }
}
