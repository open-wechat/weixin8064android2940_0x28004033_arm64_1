package g23;

import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.h0;

/* loaded from: classes.dex */
public final class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f235183d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f235184e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageView f235185f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ImageView f235186g;

    public d0(boolean z16, h0 h0Var, ImageView imageView, ImageView imageView2) {
        this.f235183d = z16;
        this.f235184e = h0Var;
        this.f235185f = imageView;
        this.f235186g = imageView2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h0 h0Var = this.f235184e;
        boolean z16 = this.f235183d;
        if (z16) {
            ImageView imageView = (ImageView) h0Var.f292782d;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
        } else {
            m2.e("MicroMsg.LuckyMoneyRecommendConvert", "[Load thumbView] Result : " + z16, null);
            ImageView imageView2 = (ImageView) h0Var.f292782d;
            if (imageView2 != null) {
                imageView2.setImageBitmap(null);
            }
            ImageView imageView3 = this.f235185f;
            if (imageView3 != null) {
                imageView3.setVisibility(0);
            }
        }
        ImageView imageView4 = this.f235186g;
        if (imageView4 != null && imageView4.getVisibility() == 4) {
            imageView4.setVisibility(0);
        }
    }
}
