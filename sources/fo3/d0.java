package fo3;

import android.graphics.Bitmap;
import android.graphics.Point;
import com.tencent.mm.plugin.scanner.ui.widget.ScanCodeProductMergeMaskView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ScanCodeProductMergeMaskView f232380d;

    /* renamed from: e */
    public final /* synthetic */ Bitmap f232381e;

    /* renamed from: f */
    public final /* synthetic */ boolean f232382f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(ScanCodeProductMergeMaskView scanCodeProductMergeMaskView, Bitmap bitmap, boolean z16) {
        super(0);
        this.f232380d = scanCodeProductMergeMaskView;
        this.f232381e = bitmap;
        this.f232382f = z16;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        int i16 = ScanCodeProductMergeMaskView.H1;
        ScanCodeProductMergeMaskView scanCodeProductMergeMaskView = this.f232380d;
        boolean z16 = scanCodeProductMergeMaskView.getMScanSource() == 4;
        boolean z17 = scanCodeProductMergeMaskView.getMScanSource() == 4;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            scanCodeProductMergeMaskView.B1 = com.tencent.mm.sdk.platformtools.x.R(this.f232381e, 0.1f, 10, true, 200L);
            m2.j("MicroMsg.ScanCodeProductMergeMaskView", "blurBitmap cost: %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Exception e16) {
            m2.n("MicroMsg.ScanCodeProductMergeMaskView", e16, "blurBitmap exception", new Object[0]);
        }
        Bitmap bitmap = scanCodeProductMergeMaskView.B1;
        if (bitmap != null && !bitmap.isRecycled()) {
            Bitmap bitmap2 = scanCodeProductMergeMaskView.B1;
            kotlin.jvm.internal.o.d(bitmap2);
            bitmap2.getWidth();
            Bitmap bitmap3 = scanCodeProductMergeMaskView.B1;
            kotlin.jvm.internal.o.d(bitmap3);
            bitmap3.getHeight();
            if (z16) {
                Bitmap bitmap4 = scanCodeProductMergeMaskView.B1;
                kotlin.jvm.internal.o.d(bitmap4);
                int width = bitmap4.getWidth();
                Bitmap bitmap5 = scanCodeProductMergeMaskView.B1;
                kotlin.jvm.internal.o.d(bitmap5);
                int height = bitmap5.getHeight();
                int measuredWidth = scanCodeProductMergeMaskView.getMeasuredWidth();
                int measuredHeight = scanCodeProductMergeMaskView.getMeasuredHeight();
                float f16 = width;
                float f17 = height;
                float f18 = (measuredWidth * 1.0f) / measuredHeight;
                Point point = (f16 * 1.0f) / f17 < f18 ? width < measuredWidth ? new Point(width, (int) (f16 / f18)) : new Point(measuredWidth, measuredHeight) : height < measuredHeight ? new Point((int) (f18 * f17), height) : new Point(measuredWidth, measuredHeight);
                Bitmap bitmapN = com.tencent.mm.sdk.platformtools.x.N(scanCodeProductMergeMaskView.B1, point.y, point.x, true, true);
                scanCodeProductMergeMaskView.B1 = bitmapN;
                if (bitmapN != null) {
                    bitmapN.getWidth();
                }
                Bitmap bitmap6 = scanCodeProductMergeMaskView.B1;
                if (bitmap6 != null) {
                    bitmap6.getHeight();
                }
            }
            c0 c0Var = new c0(scanCodeProductMergeMaskView, z17);
            if (this.f232382f) {
                scanCodeProductMergeMaskView.post(new b0(c0Var));
            } else {
                c0Var.invoke();
            }
        }
        return oh5.f0.f319900a;
    }
}
