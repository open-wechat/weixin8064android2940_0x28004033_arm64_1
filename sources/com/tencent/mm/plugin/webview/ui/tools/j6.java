package com.tencent.mm.plugin.webview.ui.tools;

import android.graphics.drawable.Drawable;

/* loaded from: classes6.dex */
public class j6 implements zj4.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ tw4.g4 f174810a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f174811b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f174812c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f174813d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a6 f174814e;

    public j6(a6 a6Var, tw4.g4 g4Var, String str, boolean z16, boolean z17) {
        this.f174814e = a6Var;
        this.f174810a = g4Var;
        this.f174811b = str;
        this.f174812c = z16;
        this.f174813d = z17;
    }

    @Override // zj4.v
    public void a(Drawable drawable) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var;
        a6 a6Var = this.f174814e;
        a6Var.f173840f.f445356c = drawable;
        if (drawable == null || (i1Var = a6Var.f173835J) == null || !i1Var.i()) {
            return;
        }
        this.f174814e.i(this.f174810a, this.f174811b, drawable, null, this.f174812c, this.f174813d);
    }
}
