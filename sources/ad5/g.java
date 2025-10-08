package ad5;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.scanlib.ui.ScanView;
import com.tencent.stubs.logger.Log;

/* loaded from: classes13.dex */
public class g extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ScanView f2568a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(ScanView scanView, Looper looper) {
        super(looper);
        this.f2568a = scanView;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        this.f2568a.f201920i = System.currentTimeMillis();
        if (((xc5.c) this.f2568a.f201916e).f422473c) {
            if (!"auto".equals(((xc5.c) this.f2568a.f201916e).d(true))) {
                ((xc5.c) this.f2568a.f201916e).j("auto");
            }
            ScanView scanView = this.f2568a;
            xc5.c cVar = (xc5.c) scanView.f201916e;
            if (cVar.f422471a != null && cVar.f422473c) {
                try {
                    cVar.f422471a.autoFocus(scanView);
                } catch (Exception e16) {
                    Log.w(xc5.c.f422470q, "autoFocus() " + e16.getMessage());
                }
            }
            Log.i("ScanView", "do auto focus");
        }
    }
}
