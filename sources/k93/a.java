package k93;

import com.tencent.mm.dynamicbackground.view.DynamicBackgroundGLSurfaceView;
import com.tencent.mm.plugin.multitask.ui.bg.DynamicBgContainer;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DynamicBgContainer f287829d;

    public a(DynamicBgContainer dynamicBgContainer) {
        this.f287829d = dynamicBgContainer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.DynamicBgContainer.", "hide gradient", null);
        DynamicBackgroundGLSurfaceView dynamicBgSurfaceView = this.f287829d.getDynamicBgSurfaceView();
        if (dynamicBgSurfaceView != null) {
            dynamicBgSurfaceView.setShowGradientView(false);
        }
    }
}
