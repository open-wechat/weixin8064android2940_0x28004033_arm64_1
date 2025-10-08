package com.tencent.mm.xcompat.recyclerview.widget;

import android.view.View;

/* loaded from: classes15.dex */
public class i2 {

    /* renamed from: a, reason: collision with root package name */
    public final h2 f201166a;

    /* renamed from: b, reason: collision with root package name */
    public final g2 f201167b = new g2();

    public i2(h2 h2Var) {
        this.f201166a = h2Var;
    }

    public View a(int i16, int i17, int i18, int i19) {
        h2 h2Var = this.f201166a;
        int iA = h2Var.a();
        int iB = h2Var.b();
        int i26 = i17 > i16 ? 1 : -1;
        View view = null;
        while (i16 != i17) {
            View childAt = h2Var.getChildAt(i16);
            int iC = h2Var.c(childAt);
            int iD = h2Var.d(childAt);
            g2 g2Var = this.f201167b;
            g2Var.f201157b = iA;
            g2Var.f201158c = iB;
            g2Var.f201159d = iC;
            g2Var.f201160e = iD;
            if (i18 != 0) {
                g2Var.f201156a = i18 | 0;
                if (g2Var.a()) {
                    return childAt;
                }
            }
            if (i19 != 0) {
                g2Var.f201156a = i19 | 0;
                if (g2Var.a()) {
                    view = childAt;
                }
            }
            i16 += i26;
        }
        return view;
    }
}
