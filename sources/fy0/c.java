package fy0;

import android.os.Message;
import android.view.Choreographer;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public final class c implements Choreographer.FrameCallback {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f234028d;

    public c(d dVar) {
        this.f234028d = dVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j16) {
        b bVar;
        d dVar = this.f234028d;
        dVar.getClass();
        long j17 = j16 / 1000000;
        WeakReference weakReference = dVar.f234029a;
        if (weakReference != null && (bVar = (b) weakReference.get()) != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            messageObtain.obj = Long.valueOf(j17);
            ((e) bVar).sendMessage(messageObtain);
        }
        if (dVar.f234032d) {
            dVar.f234030b.postFrameCallback(dVar.f234031c);
        }
    }
}
