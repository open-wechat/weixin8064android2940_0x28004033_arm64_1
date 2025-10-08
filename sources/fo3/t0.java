package fo3;

import com.tencent.mm.plugin.scanner.ui.widget.ScanInfoMaskView;

/* loaded from: classes3.dex */
public final class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanInfoMaskView f232476d;

    public t0(ScanInfoMaskView scanInfoMaskView) {
        this.f232476d = scanInfoMaskView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f232476d.requestLayout();
    }
}
