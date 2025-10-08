package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes9.dex */
public final class v0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w0 f125151d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f125152e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CharSequence f125153f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f125154g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f125155h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ DialogInterface.OnCancelListener f125156i;

    public v0(w0 w0Var, Context context, CharSequence charSequence, boolean z16, int i16, DialogInterface.OnCancelListener onCancelListener) {
        this.f125151d = w0Var;
        this.f125152e = context;
        this.f125153f = charSequence;
        this.f125154g = z16;
        this.f125155h = i16;
        this.f125156i = onCancelListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f125151d.f125210a = com.tencent.mm.ui.widget.dialog.r3.g(this.f125152e, this.f125153f, this.f125154g, this.f125155h, this.f125156i);
    }
}
