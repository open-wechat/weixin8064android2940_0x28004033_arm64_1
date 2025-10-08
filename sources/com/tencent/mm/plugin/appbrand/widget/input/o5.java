package com.tencent.mm.plugin.appbrand.widget.input;

import android.graphics.Rect;
import android.view.ViewTreeObserver;

/* loaded from: classes12.dex */
public class o5 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ p5 f86330d;

    public o5(p5 p5Var) {
        this.f86330d = p5Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        p5 p5Var = this.f86330d;
        if (p5Var.f86355b != null) {
            Rect rect = p5Var.f86357d;
            int i16 = rect.bottom;
            p5Var.f86358e.getWindowVisibleDisplayFrame(rect);
            if (p5Var.f86357d.bottom != i16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.KeyboardHeightProvider", "onGlobalLayout: %s, %s", Integer.valueOf(i16), p5Var.f86357d.toShortString());
                p5.a(p5Var);
            }
        }
    }
}
