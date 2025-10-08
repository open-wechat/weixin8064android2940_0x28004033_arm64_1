package com.tencent.mm.feature.emoji;

import android.content.Context;
import wq4.xf0;

/* loaded from: classes10.dex */
public final class n3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f62539d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r3 f62540e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xf0 f62541f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f62542g;

    public n3(Context context, r3 r3Var, xf0 xf0Var, String str) {
        this.f62539d = context;
        this.f62540e = r3Var;
        this.f62541f = xf0Var;
        this.f62542g = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f62539d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, false);
        i1Var.f198461i = l3.f62511d;
        i1Var.f198469q = new m3(this.f62540e, this.f62541f, this.f62542g, context);
        i1Var.u();
    }
}
