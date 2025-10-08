package ad5;

import android.graphics.Point;
import com.tencent.scanlib.ui.ScanView;

/* loaded from: classes13.dex */
public class f implements xc5.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ScanView f2567a;

    public f(ScanView scanView) {
        this.f2567a = scanView;
    }

    @Override // xc5.h
    public void a() {
        ScanView scanView = this.f2567a;
        ((xc5.c) scanView.f201916e).l(new Point(scanView.f201915d.getWidth(), scanView.f201915d.getHeight()));
        scanView.i(new e(this));
    }
}
