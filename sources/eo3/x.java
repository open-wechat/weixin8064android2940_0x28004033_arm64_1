package eo3;

import com.tencent.mm.plugin.scanner.ui.scangoods.widget.ScanGoodsMaskView;
import java.util.TimerTask;
import rd5.t0;

/* loaded from: classes13.dex */
public final class x extends TimerTask {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanGoodsMaskView f222540d;

    public x(ScanGoodsMaskView scanGoodsMaskView) {
        this.f222540d = scanGoodsMaskView;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        ((t0) t0.f344539d).B(new w(this.f222540d));
    }
}
