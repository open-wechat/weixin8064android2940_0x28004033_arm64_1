package com.tencent.mm.plugin.appbrand.ui;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public class d9 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b9 f84436d;

    public d9(b9 b9Var) {
        this.f84436d = b9Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        int i16;
        b9 b9Var = this.f84436d;
        FrameLayout frameLayout = b9Var.K;
        if (frameLayout == null) {
            return true;
        }
        frameLayout.getViewTreeObserver().removeOnPreDrawListener(this);
        if (mt4.a.a(b9Var.getContext()) == null) {
            return true;
        }
        int[] iArr = new int[2];
        b9Var.getLocationInWindow(iArr);
        if (iArr[1] != 0) {
            return true;
        }
        WeakHashMap weakHashMap = g4.o1.f235921a;
        g4.v2 v2VarA = g4.e1.a(b9Var);
        if (v2VarA != null && (i16 = v2VarA.f235962a.h(1).f419669b) > 0) {
            b9Var.h6(i16);
        }
        return true;
    }
}
