package com.tencent.matrix.lifecycle;

/* loaded from: classes6.dex */
public final class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f34324d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f34325e;

    public z0(di5.l lVar, k kVar) {
        this.f34324d = lVar;
        this.f34325e = kVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f34324d.invoke(this.f34325e);
    }

    public String toString() {
        return String.valueOf(this.f34325e);
    }
}
