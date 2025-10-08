package ti;

import android.content.Context;
import com.tencent.matrix.trace.view.FloatFrameView;

/* loaded from: classes11.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f364651d;

    public e(Context context) {
        this.f364651d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        i.f364657o = new i(this.f364651d, new FloatFrameView(this.f364651d));
        Object obj = i.f364658p;
        synchronized (obj) {
            obj.notifyAll();
        }
    }
}
