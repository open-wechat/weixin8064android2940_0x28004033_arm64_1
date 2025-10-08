package eo3;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.scanner.ui.scangoods.widget.ScanGoodsMaskView;

/* loaded from: classes13.dex */
public final class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanGoodsMaskView f222505d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f222506e;

    public i0(ScanGoodsMaskView scanGoodsMaskView, Bitmap bitmap) {
        this.f222505d = scanGoodsMaskView;
        this.f222506e = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hn3.e eVar = hn3.e.f263451d;
        ScanGoodsMaskView scanGoodsMaskView = this.f222505d;
        scanGoodsMaskView.T = true;
        scanGoodsMaskView.U = true;
        scanGoodsMaskView.x(this.f222506e);
    }
}
