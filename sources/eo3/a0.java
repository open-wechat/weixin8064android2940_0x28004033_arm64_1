package eo3;

import android.os.Vibrator;
import com.tencent.mm.plugin.scanner.ui.scangoods.widget.ScanGoodsMaskView;

/* loaded from: classes13.dex */
public final class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanGoodsMaskView f222483d;

    public a0(ScanGoodsMaskView scanGoodsMaskView) {
        this.f222483d = scanGoodsMaskView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Vibrator vibrator = this.f222483d.f150296r1;
        if (vibrator != null) {
            vibrator.vibrate(10L);
        }
    }
}
