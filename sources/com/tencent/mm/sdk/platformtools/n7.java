package com.tencent.mm.sdk.platformtools;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class n7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i7 f182359d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n7(i7 i7Var) {
        super(1);
        this.f182359d = i7Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(((WeakReference) obj).get() == this.f182359d);
    }
}
