package uv0;

import android.os.Looper;

/* loaded from: classes8.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f f376200d;

    public e(f fVar) {
        this.f376200d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Looper.myQueue().addIdleHandler(new d(this));
    }
}
