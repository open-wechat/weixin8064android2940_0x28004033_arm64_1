package fo3;

import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.scanner.ui.widget.ScanCodeProductMergeMaskView;
import com.tencent.mm.plugin.scanner.ui.widget.ScanProductMaskDecorView;

/* loaded from: classes13.dex */
public final class e0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ ScanCodeProductMergeMaskView f232385d;

    public e0(ScanCodeProductMergeMaskView scanCodeProductMergeMaskView) {
        this.f232385d = scanCodeProductMergeMaskView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        ScanCodeProductMergeMaskView scanCodeProductMergeMaskView = this.f232385d;
        ScanProductMaskDecorView scanProductMaskDecorView = scanCodeProductMergeMaskView.f150361u1;
        if (scanProductMaskDecorView == null) {
            kotlin.jvm.internal.o.o("scanProductListView");
            throw null;
        }
        scanProductMaskDecorView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        ScanProductMaskDecorView scanProductMaskDecorView2 = scanCodeProductMergeMaskView.f150361u1;
        if (scanProductMaskDecorView2 == null) {
            kotlin.jvm.internal.o.o("scanProductListView");
            throw null;
        }
        if (scanProductMaskDecorView2 != null) {
            scanProductMaskDecorView2.d(scanCodeProductMergeMaskView.getMBottomExtraHeight() + scanCodeProductMergeMaskView.getProductListBottomMarginDelta());
        } else {
            kotlin.jvm.internal.o.o("scanProductListView");
            throw null;
        }
    }
}
