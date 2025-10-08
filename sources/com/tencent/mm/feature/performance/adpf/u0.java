package com.tencent.mm.feature.performance.adpf;

import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes11.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ w0 f63549d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(w0 w0Var) {
        super(0);
        this.f63549d = w0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return ((ReentrantLock) ((oh5.n) this.f63549d.f63555a).getValue()).newCondition();
    }
}
