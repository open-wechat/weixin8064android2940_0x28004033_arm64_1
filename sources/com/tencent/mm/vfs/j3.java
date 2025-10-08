package com.tencent.mm.vfs;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class j3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f199698d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(boolean z16) {
        super(1);
        this.f199698d = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        WeakReference it = (WeakReference) obj;
        kotlin.jvm.internal.o.g(it, "it");
        k3 k3Var = (k3) it.get();
        if (k3Var == null) {
            return Boolean.TRUE;
        }
        k3Var.f199714b = this.f199698d;
        return Boolean.FALSE;
    }
}
