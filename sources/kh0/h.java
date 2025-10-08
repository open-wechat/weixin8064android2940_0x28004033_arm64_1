package kh0;

import android.view.Choreographer;

/* loaded from: classes2.dex */
public final class h implements Choreographer.FrameCallback {

    /* renamed from: d */
    public final /* synthetic */ i f289449d;

    public h(i iVar) {
        this.f289449d = iVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j16) {
        this.f289449d.b(false);
    }
}
