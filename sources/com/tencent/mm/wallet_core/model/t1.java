package com.tencent.mm.wallet_core.model;

import java.util.HashSet;

/* loaded from: classes10.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f200635d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(di5.a aVar) {
        super(1);
        this.f200635d = aVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        HashSet hashSet = z1.f200685b;
        di5.a aVar = this.f200635d;
        synchronized (hashSet) {
            z1.f200686c.remove(aVar);
        }
        return oh5.f0.f319900a;
    }
}
