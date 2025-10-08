package rg;

import android.view.Choreographer;

/* loaded from: classes10.dex */
public final class h0 implements Choreographer.VsyncCallback {

    /* renamed from: a, reason: collision with root package name */
    public final Choreographer.VsyncCallback f345303a;

    public h0(Choreographer.VsyncCallback callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f345303a = callback;
    }

    public boolean equals(Object obj) {
        return kotlin.jvm.internal.o.b(this.f345303a, obj);
    }

    public int hashCode() {
        return this.f345303a.hashCode();
    }

    @Override // android.view.Choreographer.VsyncCallback
    public void onVsync(Choreographer.FrameData data) {
        kotlin.jvm.internal.o.g(data, "data");
        b0.f345237f.h(this.f345303a.getClass().getName(), this.f345303a.hashCode(), new g0(this, data));
    }
}
