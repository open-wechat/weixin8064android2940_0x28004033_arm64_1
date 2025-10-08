package ki1;

import android.graphics.Point;
import android.view.WindowManager;
import com.tencent.mm.plugin.ball.view.ContentFloatBallView;

/* loaded from: classes13.dex */
public final class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WindowManager.LayoutParams f289895d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Point f289896e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ContentFloatBallView f289897f;

    public z(WindowManager.LayoutParams layoutParams, Point point, ContentFloatBallView contentFloatBallView) {
        this.f289895d = layoutParams;
        this.f289896e = point;
        this.f289897f = contentFloatBallView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Point point = this.f289896e;
        int i16 = point.x;
        WindowManager.LayoutParams layoutParams = this.f289895d;
        layoutParams.width = i16;
        layoutParams.height = point.y;
        ContentFloatBallView contentFloatBallView = this.f289897f;
        WindowManager windowManager = contentFloatBallView.f88008m;
        if (windowManager != null) {
            windowManager.updateViewLayout(contentFloatBallView, layoutParams);
        }
    }
}
