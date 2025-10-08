package com.tencent.mm.plugin.finder.live.widget;

import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class c30 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v30 f111395d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f111396e;

    public c30(v30 v30Var, ViewGroup viewGroup) {
        this.f111395d = v30Var;
        this.f111396e = viewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f111395d.getClass();
        this.f111396e.animate().setDuration(100L).scaleX(1.0f).scaleY(1.0f).start();
    }
}
