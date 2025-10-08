package fo3;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.plugin.scanner.ui.widget.ScanSharedMaskView;

/* loaded from: classes13.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanSharedMaskView f232507d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(ScanSharedMaskView scanSharedMaskView) {
        super(1);
        this.f232507d = scanSharedMaskView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null && !bitmap.isRecycled()) {
            ScanSharedMaskView scanSharedMaskView = this.f232507d;
            scanSharedMaskView.f150426r = bitmap;
            ImageView imageView = scanSharedMaskView.f150421m;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("blurMaskView");
                throw null;
            }
            imageView.setImageBitmap(bitmap);
            ImageView imageView2 = scanSharedMaskView.f150421m;
            if (imageView2 == null) {
                kotlin.jvm.internal.o.o("blurMaskView");
                throw null;
            }
            imageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        return oh5.f0.f319900a;
    }
}
