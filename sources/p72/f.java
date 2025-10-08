package p72;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.appbrand.ui.t5;
import com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ScreenShotView;
import oh5.f0;

/* loaded from: classes.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScreenShotView f325603d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f325604e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f325605f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f325606g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f325607h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ScreenShotView screenShotView, Bitmap bitmap, boolean z16, float f16, float f17) {
        super(0);
        this.f325603d = screenShotView;
        this.f325604e = bitmap;
        this.f325605f = z16;
        this.f325606g = f16;
        this.f325607h = f17;
    }

    @Override // di5.a
    public Object invoke() {
        ScreenShotView screenShotView = this.f325603d;
        screenShotView.f105735m.setVisibility(0);
        ImageView imageView = screenShotView.f105735m;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null) {
            Context context = screenShotView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            float fA = t5.a(context, this.f325605f ? 40 : 32);
            float f16 = this.f325606g;
            layoutParams.height = (int) (fA * f16);
            layoutParams.width = (int) (imageView.getHeight() * this.f325607h);
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                kotlin.jvm.internal.o.f(screenShotView.getContext(), "getContext(...)");
                kotlin.jvm.internal.o.f(screenShotView.getContext(), "getContext(...)");
                ((RelativeLayout.LayoutParams) layoutParams).setMargins((int) (t5.a(r7, 16) * f16), 0, 0, (int) (t5.a(r0, 16) * f16));
            }
            imageView.setLayoutParams(layoutParams);
        }
        imageView.setImageBitmap(this.f325604e);
        return f0.f319900a;
    }
}
