package t42;

import android.view.View;

/* loaded from: classes2.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f360975d;

    public i(l lVar) {
        this.f360975d = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l lVar = this.f360975d;
        y42.l0 l0Var = lVar.f12658g;
        View view = lVar.f12655d;
        if (l0Var == null || view == null) {
            return;
        }
        lVar.F(l0Var, view);
    }
}
