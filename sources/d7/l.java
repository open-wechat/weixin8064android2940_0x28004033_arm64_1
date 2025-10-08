package d7;

import android.os.Handler;
import android.os.HandlerThread;

/* loaded from: classes15.dex */
public class l {

    /* renamed from: a */
    public int f208475a;

    /* renamed from: b */
    public int f208476b;

    /* renamed from: c */
    public int f208477c = 255;

    /* renamed from: d */
    public int f208478d;

    /* renamed from: e */
    public HandlerThread f208479e;

    /* renamed from: f */
    public Handler f208480f;

    /* renamed from: g */
    public k f208481g;

    public synchronized void a(int i16, int i17, int i18, k kVar) {
        if (i16 < 1 || i18 < 0 || kVar == null) {
            return;
        }
        try {
            this.f208476b = i16;
            this.f208475a = i17;
            this.f208478d = i18;
            this.f208481g = kVar;
            HandlerThread handlerThread = new HandlerThread("RepeatExecutor");
            this.f208479e = handlerThread;
            handlerThread.start();
            j jVar = new j(this, this.f208479e.getLooper());
            this.f208480f = jVar;
            jVar.sendEmptyMessage(101);
        } catch (Throwable unused) {
        }
    }
}
