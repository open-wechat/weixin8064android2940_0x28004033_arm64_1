package sy0;

import android.os.Handler;
import android.os.Message;
import com.tencent.mm.picker.base.view.WheelView;

/* loaded from: classes14.dex */
public final class d extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final WheelView f359533a;

    public d(WheelView wheelView) {
        this.f359533a = wheelView;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i16 = message.what;
        WheelView wheelView = this.f359533a;
        if (i16 == 1000) {
            wheelView.invalidate();
            return;
        }
        if (i16 == 2000) {
            wheelView.f(ty0.b.FLING);
        } else {
            if (i16 != 3000) {
                return;
            }
            Runnable runnable = wheelView.f68205m;
            wheelView.removeCallbacks(runnable);
            wheelView.postDelayed(runnable, 200L);
        }
    }
}
