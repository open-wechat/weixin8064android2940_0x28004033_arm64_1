package androidx.loader.content;

import android.os.Binder;
import android.os.Process;
import c4.q;

/* loaded from: classes11.dex */
public class g extends l {

    /* renamed from: e */
    public final /* synthetic */ m f7352e;

    public g(m mVar) {
        this.f7352e = mVar;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        m mVar = this.f7352e;
        mVar.f7367h.set(true);
        Object objOnLoadInBackground = null;
        try {
            Process.setThreadPriority(10);
            a aVar = (a) mVar;
            try {
                objOnLoadInBackground = aVar.f7350p.onLoadInBackground();
            } catch (q e16) {
                if (!aVar.f7366g.get()) {
                    throw e16;
                }
            }
            Binder.flushPendingCommands();
            return objOnLoadInBackground;
        } finally {
        }
    }
}
