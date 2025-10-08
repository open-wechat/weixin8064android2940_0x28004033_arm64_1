package fo3;

import android.graphics.Bitmap;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import com.tencent.mm.plugin.scanner.ui.widget.ScanCodeMaskView;

/* loaded from: classes7.dex */
public final class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanCodeMaskView f232480d;

    public u(ScanCodeMaskView scanCodeMaskView) {
        this.f232480d = scanCodeMaskView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        int i16 = ScanCodeMaskView.f150347l1;
        ScanCodeMaskView scanCodeMaskView = this.f232480d;
        if (scanCodeMaskView.isViewDestroy || (bitmap = scanCodeMaskView.C) == null) {
            return;
        }
        kotlin.jvm.internal.o.d(bitmap);
        if (bitmap.isRecycled()) {
            return;
        }
        ImageView imageView = scanCodeMaskView.B;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("frameImage");
            throw null;
        }
        imageView.setImageBitmap(scanCodeMaskView.C);
        ImageView imageView2 = scanCodeMaskView.B;
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("frameImage");
            throw null;
        }
        imageView2.setVisibility(0);
        ImageView imageView3 = scanCodeMaskView.B;
        if (imageView3 == null) {
            kotlin.jvm.internal.o.o("frameImage");
            throw null;
        }
        imageView3.setAlpha(0.0f);
        ImageView imageView4 = scanCodeMaskView.B;
        if (imageView4 == null) {
            kotlin.jvm.internal.o.o("frameImage");
            throw null;
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = imageView4.animate();
        if (viewPropertyAnimatorAnimate != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        ImageView imageView5 = scanCodeMaskView.B;
        if (imageView5 == null) {
            kotlin.jvm.internal.o.o("frameImage");
            throw null;
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate2 = imageView5.animate();
        if (viewPropertyAnimatorAnimate2 == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate2.alpha(1.0f)) == null || (duration = viewPropertyAnimatorAlpha.setDuration(200L)) == null) {
            return;
        }
        duration.start();
    }
}
