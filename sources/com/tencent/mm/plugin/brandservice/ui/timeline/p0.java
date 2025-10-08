package com.tencent.mm.plugin.brandservice.ui.timeline;

import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f88806d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(BizTestUI bizTestUI) {
        super(0);
        this.f88806d = bizTestUI;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        BizTestUI bizTestUI = this.f88806d;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(bizTestUI);
        g0Var.setTitle("Pkg Info");
        g0Var.s(uk1.l.f373586a.g());
        g0Var.o(3);
        g0Var.z(3);
        g0Var.x(bizTestUI.getString(R.string.f48130fz1), true, null);
        g0Var.show();
        return oh5.f0.f319900a;
    }
}
