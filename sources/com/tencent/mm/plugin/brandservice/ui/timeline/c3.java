package com.tencent.mm.plugin.brandservice.ui.timeline;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class c3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f88691d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(BizTestUI bizTestUI) {
        super(0);
        this.f88691d = bizTestUI;
    }

    @Override // di5.a
    public Object invoke() {
        BizTestUI bizTestUI = this.f88691d;
        AppCompatActivity context = bizTestUI.getContext();
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.f198322f = true;
        aVar.f198320d = bizTestUI.h;
        aVar.f198315a = "\u8bf7\u8f93\u5165\u94fe\u63a5";
        aVar.f198338v = c05.b.a(context).getString(R.string.f46478x1);
        aVar.f198339w = c05.b.a(context).getString(R.string.f46319sg);
        aVar.E = new b3(bizTestUI);
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.f50314wd);
        g0Var.e(aVar);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        g0Var.show();
        return oh5.f0.f319900a;
    }
}
