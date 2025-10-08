package k55;

import android.view.ViewTreeObserver;

/* loaded from: classes12.dex */
public final class w implements ViewTreeObserver.OnScrollChangedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f286523a;

    public w(k0 k0Var) {
        this.f286523a = k0Var;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        this.f286523a.j();
    }
}
