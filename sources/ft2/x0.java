package ft2;

import android.os.HandlerThread;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes10.dex */
public final class x0 {

    /* renamed from: k */
    public static int f233546k;

    /* renamed from: a */
    public HandlerThread f233547a;

    /* renamed from: b */
    public HandlerThread f233548b;

    /* renamed from: c */
    public q3 f233549c;

    /* renamed from: d */
    public q3 f233550d;

    /* renamed from: e */
    public q3 f233551e;

    /* renamed from: f */
    public ExecutorService f233552f;

    /* renamed from: g */
    public ExecutorService f233553g;

    /* renamed from: h */
    public ExecutorService f233554h;

    /* renamed from: i */
    public HandlerThread f233555i;

    /* renamed from: j */
    public q3 f233556j;

    public x0() {
        HandlerThread handlerThread = new HandlerThread("smartGalleryQueryHandlerThread", 10);
        this.f233547a = handlerThread;
        this.f233549c = null;
        handlerThread.start();
        HandlerThread handlerThread2 = new HandlerThread("galleryAssistHandlerThread", 10);
        this.f233548b = handlerThread2;
        this.f233550d = null;
        handlerThread2.start();
        this.f233551e = null;
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors() / 2;
        if (iAvailableProcessors < 2) {
            iAvailableProcessors = 2;
        } else if (iAvailableProcessors > 4) {
            iAvailableProcessors = 4;
        }
        f233546k = iAvailableProcessors;
        rd5.u0 u0Var = rd5.t0.f344539d;
        int i16 = f233546k;
        this.f233552f = ((rd5.t0) u0Var).n("gly-tp_q", i16, i16, new LinkedBlockingQueue());
        rd5.u0 u0Var2 = rd5.t0.f344539d;
        int i17 = f233546k;
        this.f233553g = ((rd5.t0) u0Var2).n("gly-tp", i17, i17, new LinkedBlockingQueue());
        rd5.u0 u0Var3 = rd5.t0.f344539d;
        int i18 = f233546k / 2;
        this.f233554h = ((rd5.t0) u0Var3).n("gly-tp-p", i18, i18, new LinkedBlockingQueue());
        HandlerThread handlerThread3 = new HandlerThread("galleryQuerySubHandlerThread", 10);
        this.f233555i = handlerThread3;
        this.f233556j = null;
        handlerThread3.start();
    }

    public final q3 a() {
        if (this.f233551e == null) {
            this.f233551e = new q3(Looper.getMainLooper());
        }
        return this.f233551e;
    }

    public void b(Runnable runnable) {
        if (runnable == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GalleryHandlerThread", "postToAssistWorker runnable is null", null);
            return;
        }
        if (this.f233550d == null && this.f233548b != null) {
            this.f233550d = new q3(this.f233548b.getLooper());
        }
        q3 q3Var = this.f233550d;
        if (q3Var != null) {
            q3Var.post(runnable);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GalleryHandlerThread", "assistHandler is null.", null);
        }
    }

    public void c(Runnable runnable) {
        if (runnable == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GalleryHandlerThread", "postToMainThread, runnable is null", null);
        } else {
            a().post(runnable);
        }
    }

    public void d(Runnable runnable) {
        if (runnable == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GalleryHandlerThread", "postToQuerySubWorker runnable is null", null);
            return;
        }
        if (this.f233556j == null && this.f233555i != null) {
            this.f233556j = new q3(this.f233555i.getLooper());
        }
        q3 q3Var = this.f233556j;
        if (q3Var != null) {
            q3Var.post(runnable);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GalleryHandlerThread", "querySubHandler is null.", null);
        }
    }
}
