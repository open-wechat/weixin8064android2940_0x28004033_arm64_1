package com.tencent.matrix.lifecycle;

/* loaded from: classes6.dex */
public final class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f34322d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f34323e;

    public y0(di5.l lVar, k kVar) {
        this.f34322d = lVar;
        this.f34323e = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f34322d.invoke(this.f34323e);
    }
}
