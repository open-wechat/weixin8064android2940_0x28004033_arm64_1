package fo3;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.plugin.scanner.ui.widget.ScanCodeProductMergeMaskView;

/* loaded from: classes13.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanCodeProductMergeMaskView f232374d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f232375e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(ScanCodeProductMergeMaskView scanCodeProductMergeMaskView, boolean z16) {
        super(0);
        this.f232374d = scanCodeProductMergeMaskView;
        this.f232375e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        ScanCodeProductMergeMaskView scanCodeProductMergeMaskView = this.f232374d;
        Bitmap bitmap = scanCodeProductMergeMaskView.B1;
        if (bitmap != null && !bitmap.isRecycled()) {
            ImageView imageView = scanCodeProductMergeMaskView.f150359s1;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("blurView");
                throw null;
            }
            imageView.setImageBitmap(scanCodeProductMergeMaskView.B1);
            ImageView imageView2 = scanCodeProductMergeMaskView.f150359s1;
            if (imageView2 == null) {
                kotlin.jvm.internal.o.o("blurView");
                throw null;
            }
            imageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
            if (this.f232375e) {
                ImageView imageView3 = scanCodeProductMergeMaskView.f150357q1;
                if (imageView3 == null) {
                    kotlin.jvm.internal.o.o("bottomBlurView");
                    throw null;
                }
                imageView3.setImageBitmap(scanCodeProductMergeMaskView.B1);
                ImageView imageView4 = scanCodeProductMergeMaskView.f150357q1;
                if (imageView4 == null) {
                    kotlin.jvm.internal.o.o("bottomBlurView");
                    throw null;
                }
                imageView4.setVisibility(0);
                ImageView imageView5 = scanCodeProductMergeMaskView.f150357q1;
                if (imageView5 == null) {
                    kotlin.jvm.internal.o.o("bottomBlurView");
                    throw null;
                }
                imageView5.setAlpha(1.0f);
                ImageView imageView6 = scanCodeProductMergeMaskView.f150357q1;
                if (imageView6 == null) {
                    kotlin.jvm.internal.o.o("bottomBlurView");
                    throw null;
                }
                imageView6.setScaleType(ImageView.ScaleType.CENTER_CROP);
            }
            scanCodeProductMergeMaskView.f150365y1 = true;
        }
        return oh5.f0.f319900a;
    }
}
