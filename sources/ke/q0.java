package ke;

import android.view.Choreographer;

/* loaded from: classes8.dex */
public final class q0 implements Choreographer.FrameCallback {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f288678d;

    public q0(di5.a aVar) {
        this.f288678d = aVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j16) {
        this.f288678d.invoke();
    }
}
