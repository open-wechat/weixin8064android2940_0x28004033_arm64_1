package com.tencent.mm.plugin.webview.ui.tools.widget;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes7.dex */
public final class t5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y5 f177395d;

    public t5(y5 y5Var) {
        this.f177395d = y5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y5 y5Var = this.f177395d;
        MPSmileyFooter sayFooter = y5Var.getSayFooter();
        sayFooter.setVisibility(0);
        WeImageView weImageView = sayFooter.f176879i;
        if (weImageView != null) {
            weImageView.setImageResource(sayFooter.c(R.attr.f35037d7));
        }
        y5Var.getSayFooter().postInvalidate();
        y5Var.C.postInvalidate();
    }
}
