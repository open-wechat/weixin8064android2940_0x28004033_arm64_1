package eo3;

import android.graphics.Bitmap;
import android.view.TextureView;
import com.tencent.mm.plugin.scanner.ui.scangoods.widget.ScanGoodsMaskView;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes13.dex */
public final class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanGoodsMaskView f222508d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextureView f222509e;

    public j0(ScanGoodsMaskView scanGoodsMaskView, TextureView textureView) {
        this.f222508d = scanGoodsMaskView;
        this.f222509e = textureView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ScanGoodsMaskView scanGoodsMaskView = this.f222508d;
            int i16 = ScanGoodsMaskView.f150290v1;
            scanGoodsMaskView.z();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Bitmap bitmap = this.f222509e.getBitmap();
            m2.j("MicroMsg.ScanGoodsMaskView", "updatePreviewBitmap getBitmap cost: %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            ((t0) t0.f344539d).B(new i0(this.f222508d, bitmap));
        } catch (Exception e16) {
            m2.n("MicroMsg.ScanGoodsMaskView", e16, "updatePreviewBitmap exception", new Object[0]);
        }
    }
}
