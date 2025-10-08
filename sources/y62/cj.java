package y62;

import android.view.ViewGroup;

/* loaded from: classes7.dex */
public final class cj implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f430377d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kj f430378e;

    public cj(ViewGroup viewGroup, kj kjVar) {
        this.f430377d = viewGroup;
        this.f430378e = kjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f430377d.setVisibility(0);
        kj.N3(this.f430378e);
    }
}
