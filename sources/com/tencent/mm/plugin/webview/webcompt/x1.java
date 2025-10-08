package com.tencent.mm.plugin.webview.webcompt;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class x1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f177758d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(y1 y1Var) {
        super(0);
        this.f177758d = y1Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new f1(new WeakReference(this.f177758d.f177761a));
    }
}
