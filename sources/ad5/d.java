package ad5;

import android.graphics.Point;
import com.tencent.scanlib.ui.ScanView;

/* loaded from: classes13.dex */
public class d extends xc5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2563a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2564b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ScanView f2565c;

    public d(ScanView scanView, int i16, int i17) {
        this.f2565c = scanView;
        this.f2563a = i16;
        this.f2564b = i17;
    }

    @Override // xc5.e
    public void a() {
        ScanView scanView = this.f2565c;
        ((xc5.c) scanView.f201916e).l(new Point(this.f2563a, this.f2564b));
        scanView.i(new c(this));
    }
}
