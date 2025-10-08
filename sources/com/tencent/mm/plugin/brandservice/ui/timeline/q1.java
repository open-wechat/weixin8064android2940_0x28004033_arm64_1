package com.tencent.mm.plugin.brandservice.ui.timeline;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f89121d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(BizTestUI bizTestUI) {
        super(0);
        this.f89121d = bizTestUI;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity context = this.f89121d.getContext();
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        com.tencent.wechat.mm.biz.c0 c0VarC = cv.a3.f206169a.c();
        aVar.f198335s = c0VarC != null ? c0VarC.f() : null;
        aVar.f198315a = "cache config";
        aVar.f198338v = c05.b.a(context).getString(R.string.f46478x1);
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
