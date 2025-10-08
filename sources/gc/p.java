package gc;

import android.view.Window;
import com.tencent.liteapp.WxaLiteAppWidgetAdapter;

/* loaded from: classes12.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppWidgetAdapter f237214d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f237215e;

    public p(WxaLiteAppWidgetAdapter wxaLiteAppWidgetAdapter, boolean z16) {
        this.f237214d = wxaLiteAppWidgetAdapter;
        this.f237215e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WxaLiteAppWidgetAdapter wxaLiteAppWidgetAdapter = this.f237214d;
        boolean z16 = this.f237215e;
        wxaLiteAppWidgetAdapter.H = z16;
        if (z16) {
            Window window = wxaLiteAppWidgetAdapter.f27503q.getWindow();
            if (window != null) {
                window.addFlags(128);
                return;
            }
            return;
        }
        Window window2 = wxaLiteAppWidgetAdapter.f27503q.getWindow();
        if (window2 != null) {
            window2.clearFlags(128);
        }
    }
}
