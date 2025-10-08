package eo3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.scanner.ui.scangoods.widget.ScanGoodsMaskView;
import com.tencent.mm.sdk.platformtools.z5;

/* loaded from: classes10.dex */
public final class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanGoodsMaskView f222543d;

    public z(ScanGoodsMaskView scanGoodsMaskView) {
        this.f222543d = scanGoodsMaskView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z5.e(this.f222543d.getContext(), R.string.hpq);
    }
}
