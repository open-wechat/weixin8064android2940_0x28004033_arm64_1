package fo3;

import com.tencent.mm.plugin.scanner.ui.widget.ScanCodeMaskView;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public final class s implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanCodeMaskView f232465d;

    public s(ScanCodeMaskView scanCodeMaskView) {
        this.f232465d = scanCodeMaskView;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        int i16 = ScanCodeMaskView.f150347l1;
        ScanCodeMaskView scanCodeMaskView = this.f232465d;
        scanCodeMaskView.getClass();
        scanCodeMaskView.A(1.0f, 0.8f, scanCodeMaskView.U, new o(scanCodeMaskView, new r(1, scanCodeMaskView)));
        return true;
    }
}
