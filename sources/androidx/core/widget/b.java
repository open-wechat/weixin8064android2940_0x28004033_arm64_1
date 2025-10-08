package androidx.core.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import g4.o1;
import g4.x0;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c f6758d;

    public b(c cVar) {
        this.f6758d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar = this.f6758d;
        if (cVar.f6774u) {
            boolean z16 = cVar.f6772s;
            a aVar = cVar.f6760d;
            if (z16) {
                cVar.f6772s = false;
                aVar.getClass();
                long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                aVar.f6753e = jCurrentAnimationTimeMillis;
                aVar.f6755g = -1L;
                aVar.f6754f = jCurrentAnimationTimeMillis;
                aVar.f6756h = 0.5f;
            }
            if ((aVar.f6755g > 0 && AnimationUtils.currentAnimationTimeMillis() > aVar.f6755g + ((long) aVar.f6757i)) || !cVar.e()) {
                cVar.f6774u = false;
                return;
            }
            boolean z17 = cVar.f6773t;
            View view = cVar.f6762f;
            if (z17) {
                cVar.f6773t = false;
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                view.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
            if (aVar.f6754f == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
            float fA = aVar.a(jCurrentAnimationTimeMillis2);
            long j16 = jCurrentAnimationTimeMillis2 - aVar.f6754f;
            aVar.f6754f = jCurrentAnimationTimeMillis2;
            l.b(((k) cVar).f6778x, (int) (j16 * (((-4.0f) * fA * fA) + (fA * 4.0f)) * aVar.f6752d));
            WeakHashMap weakHashMap = o1.f235921a;
            x0.m(view, this);
        }
    }
}
