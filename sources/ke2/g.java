package ke2;

import android.view.ViewTreeObserver;

/* loaded from: classes9.dex */
public final class g implements ViewTreeObserver.OnScrollChangedListener {

    /* renamed from: a */
    public final /* synthetic */ j f288863a;

    public g(j jVar) {
        this.f288863a = jVar;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        this.f288863a.S(false);
    }
}
