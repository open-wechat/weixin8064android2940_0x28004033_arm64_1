package com.tencent.mm.plugin.brandservice.ui.timeline;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes6.dex */
public final class g3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f88717d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(BizTestUI bizTestUI) {
        super(0);
        this.f88717d = bizTestUI;
    }

    @Override // di5.a
    public Object invoke() {
        BizTestUI bizTestUI = this.f88717d;
        AppCompatActivity context = bizTestUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        com.tencent.mm.plugin.webview.ui.tools.widget.m1 m1Var = new com.tencent.mm.plugin.webview.ui.tools.widget.m1(context, bizTestUI.h, null, new com.tencent.mm.plugin.webview.ui.tools.widget.n1(0.0f, 0.0f, null, false, false, 0, false, false, 0, false, false, 0, true, false, false, null, false, 0, false, 0, false, 2093055, null), 4, null);
        bizTestUI.g = m1Var;
        m1Var.show();
        BizTestUI.L6(bizTestUI);
        ah0.v.T(2000L, new f3(bizTestUI));
        return oh5.f0.f319900a;
    }
}
