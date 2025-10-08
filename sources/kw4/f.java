package kw4;

import android.view.View;
import android.view.ViewPropertyAnimator;

/* loaded from: classes10.dex */
public final class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g f294414d;

    /* renamed from: e */
    public final /* synthetic */ long f294415e;

    /* renamed from: f */
    public final /* synthetic */ di5.a f294416f;

    public f(g gVar, long j16, di5.a aVar) {
        this.f294414d = gVar;
        this.f294415e = j16;
        this.f294416f = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVar = this.f294414d;
        gVar.b();
        View view = gVar.f294420d;
        if (view != null) {
            e eVar = new e(gVar);
            ViewPropertyAnimator interpolator = view.animate().setInterpolator(gVar.c());
            kotlin.jvm.internal.o.d(interpolator);
            gVar.d(interpolator);
            interpolator.setUpdateListener(eVar);
            interpolator.withEndAction(new d(gVar, this.f294416f, interpolator));
            interpolator.setDuration(this.f294415e).start();
        }
    }
}
