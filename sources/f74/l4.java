package f74;

import com.tencent.mm.plugin.ting.TingFlutterActivity;
import com.tencent.mm.ui.widget.SwipeBackLayout;

/* loaded from: classes9.dex */
public final class l4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TingFlutterActivity f226820d;

    public l4(TingFlutterActivity tingFlutterActivity) {
        this.f226820d = tingFlutterActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TingFlutterActivity tingFlutterActivity = this.f226820d;
        tingFlutterActivity.O6();
        if (tingFlutterActivity.isFinishing()) {
            return;
        }
        tw4.f.b(tingFlutterActivity);
        SwipeBackLayout swipeBackLayout = tingFlutterActivity.getSwipeBackLayout();
        if (swipeBackLayout != null) {
            swipeBackLayout.setNeedRequestActivityTranslucent(true);
            swipeBackLayout.d(false);
        }
    }
}
