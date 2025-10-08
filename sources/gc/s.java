package gc;

import android.view.View;
import android.view.Window;
import com.tencent.liteapp.WxaLiteAppWidgetAdapter;

/* loaded from: classes8.dex */
public final class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WxaLiteAppWidgetAdapter f237220d;

    /* renamed from: e */
    public final /* synthetic */ int f237221e;

    public s(WxaLiteAppWidgetAdapter wxaLiteAppWidgetAdapter, int i16) {
        this.f237220d = wxaLiteAppWidgetAdapter;
        this.f237221e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View decorView;
        Window window = this.f237220d.f27503q.getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.setSystemUiVisibility(this.f237221e);
    }
}
