package com.tencent.mm.plugin.appbrand.ui;

import android.view.View;
import android.view.Window;

/* loaded from: classes8.dex */
public class la implements View.OnSystemUiVisibilityChangeListener {

    /* renamed from: a */
    public final /* synthetic */ Window f84620a;

    public la(boolean z16, boolean z17, Window window) {
        this.f84620a = window;
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public void onSystemUiVisibilityChange(int i16) {
        if ((i16 & 4) == 0) {
            Window window = this.f84620a;
            window.getDecorView().setSystemUiVisibility(ma.i(window, true));
        }
    }
}
