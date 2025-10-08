package com.tencent.mm.plugin.appbrand.widget.input;

import android.graphics.Point;
import android.view.View;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.appbrand.page.za;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public class z0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c1 f86471d;

    public z0(c1 c1Var) {
        this.f86471d = c1Var;
    }

    public final int a() {
        com.tencent.mm.plugin.appbrand.page.p5 p5Var = this.f86471d.f86118e;
        FrameLayout frameLayout = !p5Var.isRunning() ? null : p5Var.I;
        if (frameLayout != null) {
            return frameLayout.getScrollY();
        }
        return 0;
    }

    public final void b(o4 o4Var, int i16) {
        c1 c1Var = this.f86471d;
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandInputPageOffsetHelper", "sendKeyboardEvent: %b", Boolean.valueOf(c1Var.f86122i));
        if (c1Var.f86122i) {
            com.tencent.mm.sdk.platformtools.x3.h(new y0(this, o4Var, i16));
        }
    }

    public final void c(int i16) {
        c1 c1Var = this.f86471d;
        com.tencent.mm.plugin.appbrand.page.p5 p5Var = c1Var.f86118e;
        FrameLayout frameLayout = !p5Var.isRunning() ? null : p5Var.I;
        if (frameLayout != null) {
            frameLayout.scrollTo(0, i16);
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() {
        View contentView;
        View contentView2;
        c1 c1Var = this.f86471d;
        o4 o4VarB = q1.b(c1Var.f86118e);
        if (o4VarB == null) {
            c1Var.g();
            return;
        }
        if (!c1Var.f86118e.isRunning()) {
            c1Var.g();
            return;
        }
        c1Var.f86125o = 0;
        if (o4VarB.getInputPanel() == null || o4VarB.h() == null) {
            c1Var.g();
            return;
        }
        EditText editTextH = o4VarB.h();
        View inputPanel = o4VarB.getInputPanel();
        if (com.tencent.mm.plugin.appbrand.utils.u4.c(inputPanel)) {
            b(o4VarB, 0);
            c1Var.g();
            return;
        }
        if (((t4) inputPanel).q()) {
            c1Var.f86120g = 0;
            inputPanel.getHeight();
        } else {
            inputPanel.getHeight();
            int i16 = c1Var.f86120g + 1;
            c1Var.f86120g = i16;
            if (i16 < 5) {
                c1Var.f(false);
                return;
            }
        }
        b(o4VarB, inputPanel.getHeight());
        if (!o4VarB.i()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandInputPageOffsetHelper", "[scrollUp] beginOffset, no need adjust position, notify height %d", Integer.valueOf(inputPanel.getHeight()));
            c1Var.g();
            return;
        }
        com.tencent.mm.plugin.appbrand.page.p5 p5Var = c1Var.f86118e;
        if ((p5Var.Y instanceof com.tencent.mm.plugin.appbrand.platform.window.activity.r0) && p5Var.y()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandInputPageOffsetHelper", "[scrollUp] beginOffset, in landscape skip adjust position, notify height %d", Integer.valueOf(inputPanel.getHeight()));
            c1Var.g();
            return;
        }
        int[] iArr = new int[2];
        editTextH.getLocationOnScreen(iArr);
        int i17 = iArr[1];
        editTextH.getHeight();
        WeakHashMap weakHashMap = g4.o1.f235921a;
        g4.a1.b(editTextH);
        com.tencent.mm.plugin.appbrand.page.p5 p5Var2 = c1Var.f86118e;
        ((WindowManager) p5Var2.F.getContext().getSystemService("window")).getDefaultDisplay().getSize(new Point());
        int height = editTextH.getHeight() + i17;
        inputPanel.getLocationOnScreen(iArr);
        int i18 = iArr[1];
        String adjustKeyboardTo = editTextH instanceof z1 ? ((z1) editTextH).getAdjustKeyboardTo() : null;
        s4 s4Var = (s4) editTextH;
        if (s4Var.e() && editTextH.getLayout() != null && !"bottom".equals(adjustKeyboardTo)) {
            int scrollY = editTextH.getScrollY();
            d4 d4Var = (d4) s4Var;
            int iL = (d4Var.l(editTextH.getLayout().getLineForOffset(editTextH.getSelectionStart())) + i17) - scrollY;
            int iL2 = (d4Var.l(editTextH.getLayout().getLineForOffset(editTextH.getSelectionStart()) + 1) + i17) - scrollY;
            if (iL - i17 >= editTextH.getHeight()) {
                iL = height - editTextH.getLineHeight();
            }
            if (iL2 - i17 < editTextH.getHeight()) {
                height = iL2;
            }
            i17 = iL;
        }
        if (!p5Var2.y()) {
            height += o4VarB.b();
        }
        if (i18 == height) {
            c1Var.g();
            return;
        }
        int i19 = c1Var.f86119f;
        if (i17 < i19) {
            za zaVar = p5Var2.L;
            if (zaVar != null && (contentView2 = zaVar.getContentView()) != null) {
                contentView2.scrollBy(contentView2.getScrollX(), -(zaVar.getWebScrollY() - editTextH.getTop()));
            }
            c1Var.g();
            return;
        }
        int iMax = Math.max(-a(), Math.min(height - i18, i17 - i19));
        za zaVar2 = p5Var2.L;
        if (zaVar2 != null && (contentView = zaVar2.getContentView()) != null) {
            if (s4Var.d()) {
                c(iMax + a());
            } else {
                int height2 = zaVar2.getHeight();
                int webScrollY = zaVar2.getWebScrollY();
                int iC = zc1.z.c(zaVar2.getContentHeight());
                int height3 = editTextH.getHeight();
                editTextH.getTop();
                if (s4Var.e() || (editTextH.getTop() + height3) - webScrollY > height2) {
                    int iMax2 = Math.max(0, Math.min((iC - webScrollY) - height2, iMax));
                    contentView.scrollBy(contentView.getScrollX(), iMax2);
                    c1Var.f86125o = iMax2;
                    c((iMax - iMax2) + a());
                } else {
                    c(iMax + a());
                }
            }
        }
        c1Var.g();
    }
}
