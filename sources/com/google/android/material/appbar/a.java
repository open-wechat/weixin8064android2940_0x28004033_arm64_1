package com.google.android.material.appbar;

import android.view.View;
import g4.n0;
import g4.o1;
import g4.v2;
import g4.x0;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class a implements n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f25966a;

    public a(AppBarLayout appBarLayout) {
        this.f25966a = appBarLayout;
    }

    @Override // g4.n0
    public v2 a(View view, v2 v2Var) {
        AppBarLayout appBarLayout = this.f25966a;
        appBarLayout.getClass();
        WeakHashMap weakHashMap = o1.f235921a;
        v2 v2Var2 = x0.b(appBarLayout) ? v2Var : null;
        if (!f4.c.a(appBarLayout.f25912i, v2Var2)) {
            appBarLayout.f25912i = v2Var2;
            appBarLayout.f25907d = -1;
            appBarLayout.f25908e = -1;
            appBarLayout.f25909f = -1;
        }
        return v2Var;
    }
}
