package bd4;

import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f14580d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f14581e;

    public m(y yVar, ImageView imageView) {
        this.f14580d = yVar;
        this.f14581e = imageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kotlinx.coroutines.x0 x0Var = this.f14580d.f14647c;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, null, null, new l(this.f14581e, null), 3, null);
        }
    }
}
