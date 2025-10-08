package f03;

import android.graphics.Insets;
import android.view.View;

/* loaded from: classes12.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f224868d;

    public p(q qVar) {
        this.f224868d = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q qVar = this.f224868d;
        qVar.getClass();
        c cVar = qVar.f224879b;
        if (cVar == null) {
            return;
        }
        if (cVar.q()) {
            qVar.f224881d = 0;
            View view = cVar.getView();
            qVar.e(Insets.of(0, 0, 0, view != null ? view.getMeasuredHeight() : 0));
            return;
        }
        View view2 = cVar.getView();
        if (view2 != null) {
            view2.getMeasuredHeight();
        }
        int i16 = qVar.f224881d + 1;
        qVar.f224881d = i16;
        if (i16 < 5) {
            qVar.d();
        }
    }
}
