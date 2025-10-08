package com.tencent.mm.plugin.appbrand.ui.recents;

import android.view.View;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class r1 extends g4.f2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f84915a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g4.b2 f84916b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a2 f84917c;

    public r1(a2 a2Var, c1 c1Var, g4.b2 b2Var) {
        this.f84917c = a2Var;
        this.f84915a = c1Var;
        this.f84916b = b2Var;
    }

    @Override // g4.f2, g4.e2
    public void a(View view) {
        if (view == null) {
            return;
        }
        WeakHashMap weakHashMap = g4.o1.f235921a;
        view.setTranslationY(0.0f);
        g4.o1.m(view, 1.0f);
    }

    @Override // g4.e2
    public void b(View view) {
        this.f84916b.d(null);
        a2 a2Var = this.f84917c;
        c1 c1Var = this.f84915a;
        a2Var.h(c1Var);
        a2Var.C.remove(c1Var);
        if (a2Var.o()) {
            return;
        }
        a2Var.i();
    }

    @Override // g4.f2, g4.e2
    public void c(View view) {
        this.f84917c.getClass();
    }
}
