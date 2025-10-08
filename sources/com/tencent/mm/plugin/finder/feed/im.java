package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class im implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pm f101141d;

    public im(pm pmVar) {
        this.f101141d = pmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fm fmVar = this.f101141d.f102890e;
        if (fmVar.f100895p) {
            fmVar.f100889g = null;
            fmVar.c(false, 1);
        } else {
            fmVar.f100889g = null;
            fmVar.c(false, 2);
        }
    }
}
