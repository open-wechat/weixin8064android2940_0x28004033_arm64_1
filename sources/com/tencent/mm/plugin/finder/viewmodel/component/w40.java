package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.view.TouchableLayout;

/* loaded from: classes2.dex */
public final class w40 extends h42.d {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a50 f128155g;

    public w40(a50 a50Var) {
        this.f128155g = a50Var;
    }

    @Override // h42.d
    public void n0(h42.a ev5) {
        kotlin.jvm.internal.o.g(ev5, "ev");
        int i16 = TouchableLayout.f200170d;
        int i17 = TouchableLayout.f200170d;
        a50 a50Var = this.f128155g;
        if (i17 != a50Var.f125697f || TouchableLayout.f200171e != a50Var.f125698g) {
            a50Var.D3("TOUCH");
            a50Var.f125697f = TouchableLayout.f200170d;
            a50Var.f125698g = TouchableLayout.f200171e;
        }
        a50 a50Var2 = this.f128155g;
        if (a50Var2.f125700i > 0 && (ev5 instanceof g42.f)) {
            g42.f fVar = (g42.f) ev5;
            boolean z16 = false;
            int i18 = fVar.f236016d;
            if (i18 == 1) {
                a50Var2.f125705q = false;
                long j16 = fVar.f236022j;
                a50Var2.f125704p = j16;
                if (a50Var2.f125706r) {
                    a50Var2.C3(a50Var2.f125703o == j16 ? 1 : 0, false, j16, a50Var2.f125701m, a50Var2.f125702n, false);
                }
                a50Var.f125706r = false;
                a50Var.f125703o = -1L;
                a50Var.D3("VIDEO_REAL_PLAY");
            } else if (i18 == 2) {
                a50Var2.f125695d++;
            } else if (i18 == 3) {
                a50Var2.f125701m = fVar.f236020h;
                a50Var2.f125702n = fVar.f236021i;
            }
            int i19 = a50Var.f125695d;
            int i26 = a50Var.f125700i;
            if (1 <= i26 && i26 < i19) {
                z16 = true;
            }
            if (z16 && a50Var.f125699h > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                a50 a50Var3 = this.f128155g;
                if (jCurrentTimeMillis - a50Var3.f125696e >= a50Var3.f125699h) {
                    a50Var3.f125705q = true;
                    int i27 = a50Var3.f125701m + 1;
                    a50Var3.f125701m = i27;
                    a50.B3(a50Var3, fVar.f236022j, i27, a50Var3.f125702n, false);
                    a50Var.f125703o = fVar.f236022j;
                    a50Var.D3("pausePlay");
                }
            }
            if (i18 == 17) {
                a50Var.f125706r = true;
            }
            a50 a50Var4 = this.f128155g;
            if (a50Var4.f125705q || i18 != 17) {
                return;
            }
            a50Var4.C3(0, false, a50Var4.f125704p, a50Var4.f125701m, a50Var4.f125702n, true);
        }
    }
}
