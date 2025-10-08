package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;

/* loaded from: classes.dex */
public final class v0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f152103d;

    /* renamed from: e */
    public final /* synthetic */ ColorfulSelfQRCodeUI f152104e;

    public v0(View view, ColorfulSelfQRCodeUI colorfulSelfQRCodeUI) {
        this.f152103d = view;
        this.f152104e = colorfulSelfQRCodeUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f152103d;
        Object parent = view.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
        int height = ((View) parent).getHeight();
        int iB = fi5.d.b(this.f152104e.getResources().getDisplayMetrics().density * 196);
        StringBuilder sb6 = new StringBuilder("adjustQRHeight requestLayout ");
        sb6.append(height);
        sb6.append(' ');
        sb6.append(iB);
        sb6.append(' ');
        sb6.append(view.getHeight());
        sb6.append(' ');
        int i16 = height - iB;
        sb6.append(view.getHeight() >= i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Setting.ColorfulSelfQRCodeUI", sb6.toString(), null);
        if (view.getHeight() >= i16) {
            view.getLayoutParams().height = i16;
            view.requestLayout();
        }
    }
}
