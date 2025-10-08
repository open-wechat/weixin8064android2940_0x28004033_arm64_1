package y62;

import android.view.ViewGroup;

/* loaded from: classes7.dex */
public final class ij implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f430913d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kj f430914e;

    public ij(ViewGroup viewGroup, kj kjVar) {
        this.f430913d = viewGroup;
        this.f430914e = kjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f430913d.setVisibility(0);
        kj.N3(this.f430914e);
    }
}
