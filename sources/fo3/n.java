package fo3;

import com.tencent.mm.plugin.scanner.ui.widget.ScanCodeMaskView;

/* loaded from: classes13.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanCodeMaskView f232440d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f232441e;

    public n(ScanCodeMaskView scanCodeMaskView, r rVar) {
        this.f232440d = scanCodeMaskView;
        this.f232441e = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ScanCodeMaskView scanCodeMaskView = this.f232440d;
        scanCodeMaskView.A(0.8f, 1.0f, scanCodeMaskView.V, this.f232441e);
    }
}
