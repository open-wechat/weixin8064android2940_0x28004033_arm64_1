package com.tencent.mm.plugin.webview.ui.tools;

import android.graphics.drawable.Drawable;

/* loaded from: classes6.dex */
public class k6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tw4.g4 f175543d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Drawable f175544e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f175545f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f175546g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a6 f175547h;

    public k6(a6 a6Var, tw4.g4 g4Var, Drawable drawable, String str, boolean z16) {
        this.f175547h = a6Var;
        this.f175543d = g4Var;
        this.f175544e = drawable;
        this.f175545f = str;
        this.f175546g = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        a6 a6Var = this.f175547h;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = a6Var.f173835J;
        if (i1Var == null || !i1Var.i()) {
            return;
        }
        int iMax = Math.max(0, this.f175543d.y(7));
        if (this.f175547h.n(this.f175543d, iMax, this.f175544e, this.f175545f, this.f175546g)) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var2 = a6Var.f173835J;
            int size = i1Var2.f198449J.size();
            com.tencent.mm.ui.widget.dialog.h1 h1Var = i1Var2.f198484x0;
            if (h1Var == null || iMax < 0 || iMax >= size) {
                return;
            }
            h1Var.notifyItemInserted(iMax);
        }
    }
}
