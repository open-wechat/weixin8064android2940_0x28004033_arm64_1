package gc;

import android.view.Window;
import com.tencent.liteapp.WxaLiteAppWidgetAdapter;

/* loaded from: classes8.dex */
public final class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f237218d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppWidgetAdapter f237219e;

    public r(boolean z16, WxaLiteAppWidgetAdapter wxaLiteAppWidgetAdapter) {
        this.f237218d = z16;
        this.f237219e = wxaLiteAppWidgetAdapter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16 = this.f237218d;
        WxaLiteAppWidgetAdapter wxaLiteAppWidgetAdapter = this.f237219e;
        if (z16) {
            Window window = wxaLiteAppWidgetAdapter.f27503q.getWindow();
            if (window != null) {
                window.clearFlags(8192);
                return;
            }
            return;
        }
        Window window2 = wxaLiteAppWidgetAdapter.f27503q.getWindow();
        if (window2 != null) {
            window2.addFlags(8192);
        }
    }
}
