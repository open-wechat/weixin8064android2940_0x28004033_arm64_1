package le;

import android.view.View;

/* loaded from: classes12.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f297898d;

    public j(m mVar) {
        this.f297898d = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar = this.f297898d;
        mVar.getClass();
        e eVar = mVar.f297904c;
        if (eVar == null) {
            return;
        }
        if (eVar.q()) {
            mVar.f297909h = 0;
            View view = eVar.getView();
            mVar.e(Integer.valueOf(view != null ? view.getMeasuredHeight() : 0));
            return;
        }
        View view2 = eVar.getView();
        if (view2 != null) {
            view2.getMeasuredHeight();
        }
        int i16 = mVar.f297909h + 1;
        mVar.f297909h = i16;
        if (i16 < 5) {
            mVar.d();
        }
    }
}
