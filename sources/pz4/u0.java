package pz4;

import android.view.ViewTreeObserver;

/* loaded from: classes6.dex */
public final class u0 implements ViewTreeObserver.OnScrollChangedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.a f332014a;

    public u0(di5.a aVar) {
        this.f332014a = aVar;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        this.f332014a.invoke();
    }
}
