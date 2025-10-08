package fo3;

import com.tencent.mm.plugin.scanner.ui.widget.ScanCodeProductMergeMaskView;
import com.tencent.mm.plugin.scanner.ui.widget.ScanProductMaskDecorView;

/* loaded from: classes13.dex */
public final class j0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ScanCodeProductMergeMaskView f232420d;

    public j0(ScanCodeProductMergeMaskView scanCodeProductMergeMaskView) {
        this.f232420d = scanCodeProductMergeMaskView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ScanCodeProductMergeMaskView scanCodeProductMergeMaskView = this.f232420d;
        ScanProductMaskDecorView scanProductMaskDecorView = scanCodeProductMergeMaskView.f150361u1;
        if (scanProductMaskDecorView == null) {
            kotlin.jvm.internal.o.o("scanProductListView");
            throw null;
        }
        if (scanProductMaskDecorView != null) {
            scanProductMaskDecorView.d(scanCodeProductMergeMaskView.getMBottomExtraHeight() + scanCodeProductMergeMaskView.getProductListBottomMarginDelta());
        } else {
            kotlin.jvm.internal.o.o("scanProductListView");
            throw null;
        }
    }
}
