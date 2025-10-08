package com.tencent.mm.plugin.finder.extension.reddot;

import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public final class q3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f99997d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(r4 r4Var) {
        super(0);
        this.f99997d = r4Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new n3(new WeakReference(this.f99997d));
    }
}
