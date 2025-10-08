package gc;

import android.app.Activity;
import android.os.Build;
import com.tencent.liteapp.WxaLiteAppWidgetAdapter;

/* loaded from: classes12.dex */
public final class q implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WxaLiteAppWidgetAdapter f237216d;

    /* renamed from: e */
    public final /* synthetic */ int f237217e;

    public q(WxaLiteAppWidgetAdapter wxaLiteAppWidgetAdapter, int i16) {
        this.f237216d = wxaLiteAppWidgetAdapter;
        this.f237217e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = Build.VERSION.SDK_INT;
        WxaLiteAppWidgetAdapter wxaLiteAppWidgetAdapter = this.f237216d;
        if (i16 == 26) {
            wxaLiteAppWidgetAdapter.getClass();
            rc.c.e("LiteApp.WxaLiteAppWidgetAdapter", "avoid setRequestedOrientation when Oreo", new Object[0]);
            return;
        }
        Activity activity = wxaLiteAppWidgetAdapter.f27503q;
        int i17 = this.f237217e;
        if (i17 == 0) {
            activity.setRequestedOrientation(1);
            return;
        }
        if (i17 == 1) {
            activity.setRequestedOrientation(10);
        } else if (i17 == 2) {
            activity.setRequestedOrientation(1);
        } else {
            if (i17 != 3) {
                return;
            }
            activity.setRequestedOrientation(6);
        }
    }
}
