package hw4;

import android.view.ViewPropertyAnimator;

/* loaded from: classes3.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f265506d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f265507e;

    public b(ViewPropertyAnimator viewPropertyAnimator, di5.a aVar) {
        this.f265506d = viewPropertyAnimator;
        this.f265507e = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f265506d.setUpdateListener(null);
        di5.a aVar = this.f265507e;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
