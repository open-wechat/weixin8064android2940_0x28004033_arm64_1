package com.tencent.mm.plugin.webview.core;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class x2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c3 f171985d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(c3 c3Var) {
        super(0);
        this.f171985d = c3Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new g2(new WeakReference(this.f171985d));
    }
}
