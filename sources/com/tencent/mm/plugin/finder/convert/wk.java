package com.tencent.mm.plugin.finder.convert;

import android.view.View;

/* loaded from: classes.dex */
public final class wk implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f99189d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xk f99190e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f99191f;

    public wk(kotlin.jvm.internal.h0 h0Var, xk xkVar, int i16) {
        this.f99189d = h0Var;
        this.f99190e = xkVar;
        this.f99191f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kotlin.jvm.internal.h0 h0Var = this.f99189d;
        ((View) h0Var.f292782d).animate().alpha(0.0f).setDuration(1000L).setListener(new vk(h0Var, this.f99190e, this.f99191f)).start();
    }
}
