package uv0;

import android.os.Looper;

/* loaded from: classes8.dex */
public class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o f376224d;

    public m(o oVar) {
        this.f376224d = oVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Looper.myQueue().addIdleHandler(new l(this));
    }
}
