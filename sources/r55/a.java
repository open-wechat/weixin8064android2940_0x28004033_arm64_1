package r55;

import android.view.ViewTreeObserver;

/* loaded from: classes7.dex */
public class a implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ t f342615d;

    public a(t tVar) {
        this.f342615d = tVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        t tVar = this.f342615d;
        tVar.f342664f.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (tVar.f342665g != null) {
            tVar.f342664f.getLocationInWindow(tVar.M);
        }
    }
}
