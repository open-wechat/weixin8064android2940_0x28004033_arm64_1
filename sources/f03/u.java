package f03;

import android.view.ViewGroup;
import android.view.ViewParent;

/* loaded from: classes12.dex */
public final class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f224901d;

    public u(z zVar) {
        this.f224901d = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z zVar = this.f224901d;
        if (zVar.f224927g.getParent() != null) {
            ViewParent parent = zVar.f224927g.getParent();
            kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(zVar.f224927g);
        }
    }
}
