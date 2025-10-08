package pq;

import android.view.ViewGroup;
import android.view.ViewParent;

/* loaded from: classes7.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f329737d;

    public b(g gVar) {
        this.f329737d = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVar = this.f329737d;
        gVar.f329748c.setVisibility(4);
        if (gVar.f329748c.getParent() != null) {
            gVar.f329748c.h();
            ViewParent parent = gVar.f329748c.getParent();
            kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(gVar.f329748c);
        }
    }
}
