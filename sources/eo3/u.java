package eo3;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.plugin.scanner.ui.scangoods.widget.ScanGoodsMaskView;

/* loaded from: classes13.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanGoodsMaskView f222534d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f222535e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(ScanGoodsMaskView scanGoodsMaskView, boolean z16) {
        super(0);
        this.f222534d = scanGoodsMaskView;
        this.f222535e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        ScanGoodsMaskView scanGoodsMaskView = this.f222534d;
        Bitmap bitmap = scanGoodsMaskView.V;
        if (bitmap != null && !bitmap.isRecycled()) {
            ImageView imageView = scanGoodsMaskView.C;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("blurView");
                throw null;
            }
            imageView.setImageBitmap(scanGoodsMaskView.V);
            ImageView imageView2 = scanGoodsMaskView.C;
            if (imageView2 == null) {
                kotlin.jvm.internal.o.o("blurView");
                throw null;
            }
            imageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
            if (this.f222535e) {
                ImageView imageView3 = scanGoodsMaskView.A;
                if (imageView3 == null) {
                    kotlin.jvm.internal.o.o("bottomBlurView");
                    throw null;
                }
                imageView3.setImageBitmap(scanGoodsMaskView.V);
                ImageView imageView4 = scanGoodsMaskView.A;
                if (imageView4 == null) {
                    kotlin.jvm.internal.o.o("bottomBlurView");
                    throw null;
                }
                imageView4.setVisibility(0);
                ImageView imageView5 = scanGoodsMaskView.A;
                if (imageView5 == null) {
                    kotlin.jvm.internal.o.o("bottomBlurView");
                    throw null;
                }
                imageView5.setAlpha(1.0f);
                ImageView imageView6 = scanGoodsMaskView.A;
                if (imageView6 == null) {
                    kotlin.jvm.internal.o.o("bottomBlurView");
                    throw null;
                }
                imageView6.setScaleType(ImageView.ScaleType.CENTER_CROP);
            }
            scanGoodsMaskView.S = true;
        }
        return oh5.f0.f319900a;
    }
}
