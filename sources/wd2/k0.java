package wd2;

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* loaded from: classes.dex */
public final class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x3 f390931d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f390932e;

    public k0(x3 x3Var, View view) {
        this.f390931d = x3Var;
        this.f390932e = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object systemService = this.f390931d.getContext().getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(this.f390932e.getWindowToken(), 0);
    }
}
