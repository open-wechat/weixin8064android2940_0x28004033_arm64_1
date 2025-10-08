package fo3;

import com.tencent.mm.plugin.scanner.ui.widget.ScanCodeMaskView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanCodeMaskView f232475d;

    public t(ScanCodeMaskView scanCodeMaskView) {
        this.f232475d = scanCodeMaskView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ScanCodeMaskView scanCodeMaskView = this.f232475d;
        scanCodeMaskView.setProductListBottomMarginDelta(scanCodeMaskView.getMyQrCodeButton().getHeight() - is4.a.b(scanCodeMaskView.getContext(), 64));
        m2.j("MicroMsg.ScanCodeMaskView", "productListBottomMarginDelta:" + scanCodeMaskView.getProductListBottomMarginDelta(), null);
    }
}
