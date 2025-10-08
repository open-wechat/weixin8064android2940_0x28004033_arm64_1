package com.tencent.mm.plugin.webview.ui.tools.widget;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f176975d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(m1 m1Var) {
        super(0);
        this.f176975d = m1Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new r05.j(new WeakReference(this.f176975d));
    }
}
