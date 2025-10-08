package ad5;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.scanlib.ui.ScanView;
import com.tencent.stubs.logger.Log;

/* loaded from: classes13.dex */
public class h extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ScanView f2569a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(ScanView scanView, Looper looper) {
        super(looper);
        this.f2569a = scanView;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        this.f2569a.f201919h = System.currentTimeMillis();
        Log.i("ScanView", "take one shot");
        if (((xc5.c) this.f2569a.f201916e).f422473c) {
            ScanView scanView = this.f2569a;
            ((xc5.c) scanView.f201916e).n(scanView);
        }
    }
}
