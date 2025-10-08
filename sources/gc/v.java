package gc;

import android.os.Vibrator;
import com.tencent.liteapp.WxaLiteAppWidgetAdapter;

/* loaded from: classes8.dex */
public final class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WxaLiteAppWidgetAdapter f237225d;

    /* renamed from: e */
    public final /* synthetic */ long f237226e;

    public v(WxaLiteAppWidgetAdapter wxaLiteAppWidgetAdapter, long j16) {
        this.f237225d = wxaLiteAppWidgetAdapter;
        this.f237226e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Vibrator vibrator = (Vibrator) this.f237225d.f27503q.getSystemService("vibrator");
        if (vibrator == null) {
            return;
        }
        vibrator.vibrate(this.f237226e);
    }
}
