package cc2;

import android.view.View;
import wq4.fz1;

/* loaded from: classes.dex */
public final class x2 implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h3 f22777a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f22778b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ fz1 f22779c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fz1 f22780d;

    public x2(h3 h3Var, boolean z16, View view, fz1 fz1Var, fz1 fz1Var2) {
        this.f22777a = h3Var;
        this.f22778b = view;
        this.f22779c = fz1Var;
        this.f22780d = fz1Var2;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        h3 h3Var = this.f22777a;
        dc2.e.e(h3Var, false, 1, null);
        h3Var.getClass();
        View rootView = this.f22778b;
        kotlin.jvm.internal.o.f(rootView, "$rootView");
        h3Var.u(rootView, this.f22779c, this.f22780d);
    }
}
