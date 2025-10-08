package com.tencent.mm.plugin.appbrand.widget.input;

import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.appbrand.page.za;

/* loaded from: classes8.dex */
public class x0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c1 f86450d;

    public x0(c1 c1Var) {
        this.f86450d = c1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        za zaVar;
        View contentView;
        c1 c1Var = this.f86450d;
        if (c1Var.f86118e.isRunning()) {
            com.tencent.mm.plugin.appbrand.page.p5 p5Var = c1Var.f86118e;
            FrameLayout frameLayout = !p5Var.isRunning() ? null : p5Var.I;
            if (frameLayout != null) {
                frameLayout.scrollTo(0, 0);
                if (c1Var.f86125o != 0 && (zaVar = p5Var.L) != null && (contentView = zaVar.getContentView()) != null) {
                    contentView.scrollBy(contentView.getScrollX(), -c1Var.f86125o);
                }
                Object obj = c1Var.f86117d;
                if (((t0.n) obj).f360074f <= 0) {
                    return;
                }
                for (a1 a1Var : (a1[]) ((t0.b) obj).keySet().toArray(new a1[((t0.n) obj).f360074f])) {
                    com.tencent.mm.plugin.appbrand.widget.input.autofill.o oVar = ((com.tencent.mm.plugin.appbrand.widget.input.autofill.l) a1Var).f86080a;
                    oVar.f86088e = Integer.MIN_VALUE;
                    oVar.b(3);
                }
            }
        }
    }
}
