package fo3;

import android.graphics.Bitmap;
import android.view.TextureView;
import com.tencent.mm.plugin.scanner.ui.widget.ScanCodeProductMergeMaskView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class o0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ScanCodeProductMergeMaskView f232448d;

    /* renamed from: e */
    public final /* synthetic */ TextureView f232449e;

    public o0(ScanCodeProductMergeMaskView scanCodeProductMergeMaskView, TextureView textureView) {
        this.f232448d = scanCodeProductMergeMaskView;
        this.f232449e = textureView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ScanCodeProductMergeMaskView scanCodeProductMergeMaskView = this.f232448d;
            int i16 = ScanCodeProductMergeMaskView.H1;
            scanCodeProductMergeMaskView.D();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Bitmap bitmap = this.f232449e.getBitmap();
            m2.j("MicroMsg.ScanCodeProductMergeMaskView", "updatePreviewBitmap getBitmap cost: %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            ((rd5.t0) rd5.t0.f344539d).B(new n0(this.f232448d, bitmap));
        } catch (Exception e16) {
            m2.n("MicroMsg.ScanCodeProductMergeMaskView", e16, "updatePreviewBitmap exception", new Object[0]);
        }
    }
}
