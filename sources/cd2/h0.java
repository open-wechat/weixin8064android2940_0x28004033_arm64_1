package cd2;

import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f22984d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f22985e;

    public h0(String str, ImageView imageView) {
        this.f22984d = str;
        this.f22985e = imageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d30.m0 m0Var = (d30.m0) bv4.n0.c(d30.m0.class);
        ((c30.i) m0Var).sa(this.f22984d, new g0(this.f22985e));
    }
}
