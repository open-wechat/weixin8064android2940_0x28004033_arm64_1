package wg;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes11.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public long f391845d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f391846e;

    public b(t tVar) {
        this.f391846e = tVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        t tVar = this.f391846e;
        if (tVar.f391882e) {
            return;
        }
        if (!dh.m.w(tVar.f391878a)) {
            long j16 = this.f391845d;
            tVar.getClass();
            if (kotlin.jvm.internal.o.b(Looper.myLooper(), Looper.getMainLooper())) {
                tVar.d(j16);
            } else {
                tVar.m().post(new l(tVar, j16));
            }
        }
        long j17 = this.f391845d;
        if (j17 <= 300000) {
            Handler handlerM = tVar.m();
            this.f391845d += 300000;
            handlerM.postDelayed(this, 300000L);
        } else if (j17 <= 600000) {
            Handler handlerM2 = tVar.m();
            this.f391845d += 1200000;
            handlerM2.postDelayed(this, 1200000L);
        }
    }
}
