package com.tencent.mm.plugin.webview.ui.tools.widget;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class j6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ l6 f177191d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.f0 f177192e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6(l6 l6Var, kotlin.jvm.internal.f0 f0Var) {
        super(0);
        this.f177191d = l6Var;
        this.f177192e = f0Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.webview.core.t0 t0Var;
        WeakReference weakReference = this.f177191d.f177223g;
        if (weakReference != null && (t0Var = (com.tencent.mm.plugin.webview.core.t0) weakReference.get()) != null) {
            int i16 = this.f177192e.f292775d;
            com.tencent.mm.plugin.webview.core.q0 q0Var = ((n4) t0Var).G;
            if (q0Var != null) {
                q0Var.z0(i16);
            }
        }
        return oh5.f0.f319900a;
    }
}
