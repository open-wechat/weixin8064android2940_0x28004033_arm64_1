package fo3;

import com.tencent.mm.plugin.scanner.ui.widget.ScanSharedMaskView;
import go3.s2;

/* loaded from: classes13.dex */
public final class y1 implements s2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ScanSharedMaskView f232503a;

    public y1(ScanSharedMaskView scanSharedMaskView) {
        this.f232503a = scanSharedMaskView;
    }

    @Override // go3.s2
    public void a() {
        ScanSharedMaskView scanSharedMaskView = this.f232503a;
        if (scanSharedMaskView.f150432x) {
            return;
        }
        scanSharedMaskView.c(true);
    }

    @Override // go3.s2
    public void b(boolean z16) {
    }

    @Override // go3.s2
    public void c(boolean z16) {
    }

    @Override // go3.s2
    public void d(boolean z16) {
    }
}
