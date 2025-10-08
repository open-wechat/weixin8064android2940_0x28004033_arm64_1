package bd4;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f14639d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f14640e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f14641f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ImageView f14642g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f14643h;

    public y0(z0 z0Var, Bitmap bitmap, View view, ImageView imageView, View view2) {
        this.f14639d = z0Var;
        this.f14640e = bitmap;
        this.f14641f = view;
        this.f14642g = imageView;
        this.f14643h = view2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kotlinx.coroutines.x0 x0Var = this.f14639d.f14647c;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, null, null, new x0(this.f14640e, this.f14639d, this.f14641f, this.f14642g, this.f14643h, null), 3, null);
        }
    }
}
