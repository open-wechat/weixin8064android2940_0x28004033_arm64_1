package com.tencent.mm.plugin.brandservice.ui.timeline;

import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f88703d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(BizTestUI bizTestUI) {
        super(0);
        this.f88703d = bizTestUI;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        BizTestUI bizTestUI = this.f88703d;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(bizTestUI);
        g0Var.setTitle("Pkg Info");
        ((w33.e) ((x33.i) bv4.n0.c(x33.i.class))).getClass();
        String str = "";
        for (String str2 : w33.e.f388808d) {
            str = str + str2 + " is: " + ((w33.e) ((x33.i) bv4.n0.c(x33.i.class))).Ia(str2) + "  \t\n";
        }
        g0Var.s(str);
        g0Var.o(3);
        g0Var.z(3);
        g0Var.x(bizTestUI.getString(R.string.f48130fz1), true, null);
        g0Var.show();
        com.tencent.mm.sdk.platformtools.b0.d(bizTestUI.getContext(), null, str, null);
        return oh5.f0.f319900a;
    }
}
