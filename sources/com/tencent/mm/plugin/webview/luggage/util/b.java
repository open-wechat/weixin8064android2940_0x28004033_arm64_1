package com.tencent.mm.plugin.webview.luggage.util;

import android.view.View;
import android.view.Window;

/* loaded from: classes6.dex */
public class b implements View.OnSystemUiVisibilityChangeListener {

    /* renamed from: a */
    public final /* synthetic */ Window f172599a;

    /* renamed from: b */
    public final /* synthetic */ boolean f172600b;

    public b(Window window, boolean z16) {
        this.f172599a = window;
        this.f172600b = z16;
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public void onSystemUiVisibilityChange(int i16) {
        if ((i16 & 4) == 0) {
            Window window = this.f172599a;
            window.getDecorView().setSystemUiVisibility(c.b(window, this.f172600b));
        }
    }
}
