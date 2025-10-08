package com.tencent.mm.plugin.appbrand.platform.window.activity;

import android.view.View;
import android.view.WindowInsets;
import com.tencent.mm.ui.ck;

/* loaded from: classes8.dex */
public class o0 implements View.OnApplyWindowInsetsListener {

    /* renamed from: d */
    public final /* synthetic */ int f82531d;

    /* renamed from: e */
    public final /* synthetic */ View f82532e;

    /* renamed from: f */
    public final /* synthetic */ ck f82533f;

    /* renamed from: g */
    public final /* synthetic */ n0 f82534g;

    public o0(n0 n0Var, int i16, View view, ck ckVar) {
        this.f82534g = n0Var;
        this.f82531d = i16;
        this.f82532e = view;
        this.f82533f = ckVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        synchronized (this.f82534g.f82512b) {
            this.f82534g.f82516f[this.f82531d] = this.f82532e.getRootWindowInsets();
            this.f82534g.f82515e = n0.e(windowInsets);
        }
        this.f82533f.d(this);
        return windowInsets;
    }
}
