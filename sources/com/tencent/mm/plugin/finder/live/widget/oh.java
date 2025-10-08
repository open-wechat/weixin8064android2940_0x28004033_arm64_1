package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes.dex */
public final class oh implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ uh f112712d;

    public oh(uh uhVar) {
        this.f112712d = uhVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f112712d.getModifyBottomPage().d();
    }
}
