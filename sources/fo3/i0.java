package fo3;

import android.os.Vibrator;
import com.tencent.mm.plugin.scanner.ui.widget.ScanCodeProductMergeMaskView;

/* loaded from: classes13.dex */
public final class i0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ScanCodeProductMergeMaskView f232408d;

    public i0(ScanCodeProductMergeMaskView scanCodeProductMergeMaskView) {
        this.f232408d = scanCodeProductMergeMaskView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Vibrator vibrator = this.f232408d.G1;
        if (vibrator != null) {
            vibrator.vibrate(10L);
        }
    }
}
