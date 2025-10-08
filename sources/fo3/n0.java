package fo3;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.scanner.ui.widget.ScanCodeProductMergeMaskView;

/* loaded from: classes13.dex */
public final class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanCodeProductMergeMaskView f232442d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f232443e;

    public n0(ScanCodeProductMergeMaskView scanCodeProductMergeMaskView, Bitmap bitmap) {
        this.f232442d = scanCodeProductMergeMaskView;
        this.f232443e = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hn3.e eVar = hn3.e.f263451d;
        ScanCodeProductMergeMaskView scanCodeProductMergeMaskView = this.f232442d;
        scanCodeProductMergeMaskView.f150366z1 = true;
        scanCodeProductMergeMaskView.A1 = true;
        scanCodeProductMergeMaskView.C(this.f232443e);
    }
}
