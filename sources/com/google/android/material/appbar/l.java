package com.google.android.material.appbar;

import android.view.View;
import g4.o1;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    public final View f25976a;

    /* renamed from: b, reason: collision with root package name */
    public int f25977b;

    /* renamed from: c, reason: collision with root package name */
    public int f25978c;

    /* renamed from: d, reason: collision with root package name */
    public int f25979d;

    public l(View view) {
        this.f25976a = view;
    }

    public boolean a(int i16) {
        if (this.f25979d == i16) {
            return false;
        }
        this.f25979d = i16;
        b();
        return true;
    }

    public final void b() {
        int i16 = this.f25979d;
        View view = this.f25976a;
        int top = i16 - (view.getTop() - this.f25977b);
        WeakHashMap weakHashMap = o1.f235921a;
        view.offsetTopAndBottom(top);
        view.offsetLeftAndRight(0 - (view.getLeft() - this.f25978c));
    }
}
