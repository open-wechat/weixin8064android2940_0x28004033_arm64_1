package com.tencent.mm.xcompat.viewpager2.widget;

import android.view.View;
import com.tencent.mm.xcompat.recyclerview.widget.g1;
import com.tencent.mm.xcompat.recyclerview.widget.m0;

/* loaded from: classes14.dex */
public class u extends m0 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPager2 f201406e;

    public u(ViewPager2 viewPager2) {
        this.f201406e = viewPager2;
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.d2
    public View b(g1 g1Var) {
        if (!this.f201406e.f201367t.f201379a.f201395m) {
            if (g1Var.c()) {
                return e(g1Var, g(g1Var));
            }
            if (g1Var.b()) {
                return e(g1Var, f(g1Var));
            }
        }
        return null;
    }
}
