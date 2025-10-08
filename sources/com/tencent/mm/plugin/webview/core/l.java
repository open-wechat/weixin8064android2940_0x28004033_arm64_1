package com.tencent.mm.plugin.webview.core;

import java.util.Iterator;

/* loaded from: classes6.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f171848d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(q0 q0Var) {
        super(0);
        this.f171848d = q0Var;
    }

    @Override // di5.a
    public Object invoke() {
        q0 q0Var = this.f171848d;
        q0Var.f0().a(q0Var.H);
        Iterator it = q0Var.Y.iterator();
        while (it.hasNext()) {
            ((d3) it.next()).d();
        }
        return oh5.f0.f319900a;
    }
}
