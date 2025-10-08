package com.tencent.mm.plugin.appbrand.ui.recents;

import android.view.View;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class t1 extends g4.f2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f84926a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a2 f84927b;

    public t1(a2 a2Var, c1 c1Var) {
        this.f84927b = a2Var;
        this.f84926a = c1Var;
    }

    @Override // g4.e2
    public void b(View view) {
        WeakHashMap weakHashMap = g4.o1.f235921a;
        view.setTranslationY(0.0f);
        g4.o1.m(view, 1.0f);
        a2 a2Var = this.f84927b;
        c1 c1Var = this.f84926a;
        a2Var.y(c1Var);
        a2Var.G.remove(c1Var);
        if (a2Var.o()) {
            return;
        }
        a2Var.i();
    }

    @Override // g4.f2, g4.e2
    public void c(View view) {
        this.f84927b.C(this.f84926a);
    }
}
