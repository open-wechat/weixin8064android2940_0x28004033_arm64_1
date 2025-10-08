package to;

import android.view.Choreographer;

/* loaded from: classes14.dex */
public class i implements Choreographer.FrameCallback {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f366062d;

    public i(j jVar, d dVar) {
        this.f366062d = jVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j16) {
        j jVar = this.f366062d;
        if (jVar.f366068g && !jVar.f366066e && jVar.f366067f) {
            w wVar = jVar.L;
            if (wVar.a()) {
                wVar.f366104a.removeMessages(4);
                wVar.f366104a.sendEmptyMessage(4);
            }
        }
    }
}
