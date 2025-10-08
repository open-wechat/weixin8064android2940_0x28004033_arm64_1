package eo3;

import android.graphics.Bitmap;
import android.graphics.Point;
import com.tencent.mm.plugin.scanner.ui.scangoods.widget.ScanGoodsMaskView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanGoodsMaskView f222536d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f222537e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f222538f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(ScanGoodsMaskView scanGoodsMaskView, Bitmap bitmap, boolean z16) {
        super(0);
        this.f222536d = scanGoodsMaskView;
        this.f222537e = bitmap;
        this.f222538f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = ScanGoodsMaskView.f150290v1;
        ScanGoodsMaskView scanGoodsMaskView = this.f222536d;
        boolean z16 = scanGoodsMaskView.getMScanSource() == 2;
        boolean z17 = scanGoodsMaskView.getMScanSource() == 2;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            scanGoodsMaskView.V = com.tencent.mm.sdk.platformtools.x.R(this.f222537e, 0.1f, 10, true, 200L);
            m2.j("MicroMsg.ScanGoodsMaskView", "blurBitmap cost: %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Exception e16) {
            m2.n("MicroMsg.ScanGoodsMaskView", e16, "blurBitmap exception", new Object[0]);
        }
        Bitmap bitmap = scanGoodsMaskView.V;
        if (bitmap != null && !bitmap.isRecycled()) {
            Bitmap bitmap2 = scanGoodsMaskView.V;
            kotlin.jvm.internal.o.d(bitmap2);
            bitmap2.getWidth();
            Bitmap bitmap3 = scanGoodsMaskView.V;
            kotlin.jvm.internal.o.d(bitmap3);
            bitmap3.getHeight();
            if (z16) {
                Bitmap bitmap4 = scanGoodsMaskView.V;
                kotlin.jvm.internal.o.d(bitmap4);
                int width = bitmap4.getWidth();
                Bitmap bitmap5 = scanGoodsMaskView.V;
                kotlin.jvm.internal.o.d(bitmap5);
                int height = bitmap5.getHeight();
                int measuredWidth = scanGoodsMaskView.getMeasuredWidth();
                int measuredHeight = scanGoodsMaskView.getMeasuredHeight();
                float f16 = width;
                float f17 = height;
                float f18 = (measuredWidth * 1.0f) / measuredHeight;
                Point point = (f16 * 1.0f) / f17 < f18 ? width < measuredWidth ? new Point(width, (int) (f16 / f18)) : new Point(measuredWidth, measuredHeight) : height < measuredHeight ? new Point((int) (f18 * f17), height) : new Point(measuredWidth, measuredHeight);
                Bitmap bitmapN = com.tencent.mm.sdk.platformtools.x.N(scanGoodsMaskView.V, point.y, point.x, true, true);
                scanGoodsMaskView.V = bitmapN;
                if (bitmapN != null) {
                    bitmapN.getWidth();
                }
                Bitmap bitmap6 = scanGoodsMaskView.V;
                if (bitmap6 != null) {
                    bitmap6.getHeight();
                }
            }
            u uVar = new u(scanGoodsMaskView, z17);
            if (this.f222538f) {
                scanGoodsMaskView.post(new t(uVar));
            } else {
                uVar.invoke();
            }
        }
        return oh5.f0.f319900a;
    }
}
