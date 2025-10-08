package com.tencent.mm.plugin.finder.extension.reddot;

import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes9.dex */
public final class n7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r7 f99945d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n7(r7 r7Var) {
        super(0);
        this.f99945d = r7Var;
    }

    @Override // di5.a
    public Object invoke() {
        return ((ReentrantReadWriteLock) ((oh5.n) this.f99945d.f100068c).getValue()).readLock();
    }
}
