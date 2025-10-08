package com.tencent.liteapp.ui;

import android.view.ViewTreeObserver;

/* loaded from: classes12.dex */
public class i implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f27686d;

    public i(j jVar) {
        this.f27686d = jVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        j jVar = this.f27686d;
        if (jVar.f27692c != null) {
            int i16 = jVar.f27694e.bottom;
            jVar.f27695f.getWindowVisibleDisplayFrame(this.f27686d.f27694e);
            if (this.f27686d.f27694e.bottom != i16) {
                rc.c.c("LiteApp.KeyboardHeightProvider", "onGlobalLayout: %s, %s", Integer.valueOf(i16), this.f27686d.f27694e.toShortString());
                j.b(this.f27686d);
            }
        }
    }
}
