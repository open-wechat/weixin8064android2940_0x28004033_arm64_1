package com.tencent.mm.plugin.finder.gallery;

/* loaded from: classes2.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f105530d;

    public f(h hVar) {
        this.f105530d = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f105530d.onPageSelected(0);
    }
}
