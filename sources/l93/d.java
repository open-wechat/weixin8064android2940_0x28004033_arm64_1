package l93;

import android.content.Context;
import android.view.WindowManager;
import com.tencent.mm.plugin.multitask.ui.floatball.MultiTaskNewFloatBallView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes9.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public MultiTaskNewFloatBallView f296846a;

    /* renamed from: b, reason: collision with root package name */
    public int f296847b;

    /* renamed from: c, reason: collision with root package name */
    public final WindowManager f296848c;

    public d(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f296847b = 1;
        is4.a.k(context);
        MultiTaskNewFloatBallView multiTaskNewFloatBallView = new MultiTaskNewFloatBallView(context, null, 0, 6, null);
        this.f296846a = multiTaskNewFloatBallView;
        ((CopyOnWriteArraySet) multiTaskNewFloatBallView.f141729h).add(new b(this));
        Object systemService = context.getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f296848c = (WindowManager) systemService;
    }

    public final void a() {
        MultiTaskNewFloatBallView multiTaskNewFloatBallView;
        try {
            m2.j("MicroMsg.MultiTaskNewFloatBallContainer", "detachFromWindowInternal, detach all listeners", null);
            WindowManager windowManager = this.f296848c;
            if (windowManager == null || (multiTaskNewFloatBallView = this.f296846a) == null) {
                return;
            }
            kotlin.jvm.internal.o.d(multiTaskNewFloatBallView);
            ((CopyOnWriteArraySet) multiTaskNewFloatBallView.f141729h).clear();
            ((CopyOnWriteArraySet) multiTaskNewFloatBallView.f141730i).clear();
            kotlin.jvm.internal.o.d(windowManager);
            windowManager.removeView(this.f296846a);
        } catch (Exception e16) {
            m2.n("MicroMsg.MultiTaskNewFloatBallContainer", e16, "detachFromWindowInternal exception", new Object[0]);
        }
    }

    public final void b(float f16) {
        MultiTaskNewFloatBallView multiTaskNewFloatBallView;
        m2.j("MicroMsg.MultiTaskNewFloatBallContainer", "setAlpha", null);
        MultiTaskNewFloatBallView multiTaskNewFloatBallView2 = this.f296846a;
        if (kotlin.jvm.internal.o.a(multiTaskNewFloatBallView2 != null ? Float.valueOf(multiTaskNewFloatBallView2.getAlpha()) : null, f16) || (multiTaskNewFloatBallView = this.f296846a) == null) {
            return;
        }
        multiTaskNewFloatBallView.setAlpha(f16);
    }
}
