package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;

/* loaded from: classes7.dex */
public final class t9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f164352d;

    public t9(TextStatusEditActivity textStatusEditActivity) {
        this.f164352d = textStatusEditActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s9 s9Var = s9.f164316d;
        TextStatusEditActivity context = this.f164352d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(context, 2, 0, false);
        o3Var.w(context.getResources().getString(R.string.jvc));
        oj.p0(o3Var.f198552x.getPaint());
        o3Var.v(1);
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.cze, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        TextView textView = (TextView) viewInflate.findViewById(R.id.olx);
        if (textView != null) {
            oj.p0(textView.getPaint());
        }
        o3Var.j(viewInflate);
        o3Var.F = new p64.b1(o3Var);
        o3Var.l(new p64.c1(s9Var));
        o3Var.A();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_TEXT_STATUS_DND_TIPS_EDUCATION_INT, 1);
    }
}
