package fo3;

import com.tencent.mm.plugin.scanner.ui.widget.ScanCodeMaskView;

/* loaded from: classes13.dex */
public final class q implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f232457d;

    /* renamed from: e */
    public final /* synthetic */ ScanCodeMaskView f232458e;

    public q(int i16, ScanCodeMaskView scanCodeMaskView) {
        this.f232457d = i16;
        this.f232458e = scanCodeMaskView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = this.f232457d;
        if (i16 < 2) {
            int i17 = ScanCodeMaskView.f150347l1;
            ScanCodeMaskView scanCodeMaskView = this.f232458e;
            scanCodeMaskView.getClass();
            scanCodeMaskView.A(1.0f, 0.8f, scanCodeMaskView.U, new o(scanCodeMaskView, new r(i16 + 1, scanCodeMaskView)));
        }
    }
}
