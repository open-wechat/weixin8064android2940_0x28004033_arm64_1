package eo3;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.widget.ImageView;
import com.tencent.mm.plugin.scanner.api.BaseScanRequest;
import com.tencent.mm.plugin.scanner.api.ScanGoodsRequest;
import com.tencent.mm.plugin.scanner.ui.scangoods.widget.ScanGoodsMaskView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f222499d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ScanGoodsMaskView f222500e;

    public g0(Bitmap bitmap, ScanGoodsMaskView scanGoodsMaskView) {
        this.f222499d = bitmap;
        this.f222500e = scanGoodsMaskView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16;
        ScanGoodsMaskView scanGoodsMaskView = this.f222500e;
        ImageView imageView = scanGoodsMaskView.F;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("customMaskView");
            throw null;
        }
        int i16 = scanGoodsMaskView.N;
        int i17 = scanGoodsMaskView.P;
        Bitmap bitmap = this.f222499d;
        if (bitmap == null || bitmap.isRecycled()) {
            imageView.setImageBitmap(null);
            z16 = false;
        } else {
            imageView.setImageBitmap(bitmap);
            Matrix matrix = new Matrix();
            imageView.setScaleType(ImageView.ScaleType.MATRIX);
            Matrix imageMatrix = imageView.getImageMatrix();
            float width = (i16 * 1.0f) / bitmap.getWidth();
            bitmap.getWidth();
            bitmap.getHeight();
            imageMatrix.postScale(width, width);
            imageMatrix.postTranslate(0.0f, i17 - (bitmap.getHeight() * width));
            matrix.set(imageMatrix);
            imageView.setImageMatrix(matrix);
            z16 = true;
        }
        if (!z16) {
            scanGoodsMaskView.y();
            return;
        }
        ImageView imageView2 = scanGoodsMaskView.F;
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("customMaskView");
            throw null;
        }
        imageView2.setVisibility(0);
        if (scanGoodsMaskView.getRequest() instanceof ScanGoodsRequest) {
            BaseScanRequest request = scanGoodsMaskView.getRequest();
            kotlin.jvm.internal.o.e(request, "null cannot be cast to non-null type com.tencent.mm.plugin.scanner.api.ScanGoodsRequest");
            ScanGoodsRequest scanGoodsRequest = (ScanGoodsRequest) request;
            m2.j("MicroMsg.ScanGoodsMaskView", "onSetCustomBackgroundSuccess", null);
            e65.d dVarO = ((e65.q) e65.u.d()).l(new b0(scanGoodsRequest)).o(true);
            kotlin.jvm.internal.o.f(dVarO, "serial(...)");
            e65.q qVar = (e65.q) ah0.v.S(ah0.v.S(dVarO, new c0(scanGoodsMaskView)), new d0(scanGoodsRequest, scanGoodsMaskView));
            qVar.p(new e0(scanGoodsMaskView));
            qVar.b(new f0(scanGoodsMaskView));
        }
    }
}
