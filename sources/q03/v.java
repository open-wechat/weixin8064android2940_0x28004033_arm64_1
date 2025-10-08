package q03;

import android.os.HandlerThread;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class v implements Runnable {

    /* renamed from: d */
    public static final v f332087d = new v();

    @Override // java.lang.Runnable
    public final void run() {
        if (System.currentTimeMillis() - w.f332090c >= 60000) {
            m2.j("MicroMsg.SnapShotUtilKt", "stop thread SnapShotUtil", null);
            HandlerThread handlerThread = w.f332089b;
            if (handlerThread != null) {
                handlerThread.quitSafely();
            }
            w.f332089b = null;
        }
    }
}
