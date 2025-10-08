package g23;

import android.widget.ImageView;
import kotlin.jvm.internal.h0;
import rd5.t0;

/* loaded from: classes.dex */
public final class e0 implements i13.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h0 f235188a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImageView f235189b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ImageView f235190c;

    public e0(h0 h0Var, ImageView imageView, ImageView imageView2) {
        this.f235188a = h0Var;
        this.f235189b = imageView;
        this.f235190c = imageView2;
    }

    @Override // i13.e
    public final void onComplete(boolean z16) {
        ((t0) t0.f344539d).B(new d0(z16, this.f235188a, this.f235189b, this.f235190c));
    }
}
