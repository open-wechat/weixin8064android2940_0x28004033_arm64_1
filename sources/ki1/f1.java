package ki1;

import android.os.Vibrator;
import com.tencent.mm.plugin.ball.view.FloatBallView;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes13.dex */
public class f1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FloatBallView f289729d;

    public f1(FloatBallView floatBallView) {
        this.f289729d = floatBallView;
    }

    @Override // java.lang.Runnable
    public void run() {
        FloatBallView floatBallView = this.f289729d;
        floatBallView.f88119f2 = true;
        Vibrator vibrator = floatBallView.f88124i;
        if (vibrator != null) {
            vibrator.vibrate(10L);
        }
        Iterator it = ((CopyOnWriteArraySet) floatBallView.f88134p).iterator();
        while (it.hasNext()) {
            ((zh1.e0) it.next()).e();
        }
    }
}
