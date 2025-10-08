package com.tencent.mm.plugin.webview.ui.tools.widget;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class k4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n4 f177202d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(n4 n4Var) {
        super(0);
        this.f177202d = n4Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new m(new WeakReference(this.f177202d));
    }
}
