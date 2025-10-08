package n63;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.mmplayer.render.MMSurfaceViewRender;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes13.dex */
public final class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MMSurfaceViewRender f309164d;

    /* renamed from: e */
    public final /* synthetic */ int[] f309165e;

    public c(MMSurfaceViewRender mMSurfaceViewRender, int[] iArr) {
        this.f309164d = mMSurfaceViewRender;
        this.f309165e = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f0 f0Var;
        lt0.d surfaceViewSwitchHelper = this.f309164d.getSurfaceViewSwitchHelper();
        if (surfaceViewSwitchHelper != null) {
            int[] iArr = this.f309165e;
            int i16 = iArr[0];
            int i17 = iArr[1];
            View viewFindViewWithTag = surfaceViewSwitchHelper.f300297a.findViewWithTag("MMSurfaceViewSwitchHelper.COVER_VIEW");
            if (viewFindViewWithTag != null) {
                m2.s(surfaceViewSwitchHelper.b(), "onSurfaceViewSizeChange [" + i16 + " x " + i17 + "] captureBitmap:" + surfaceViewSwitchHelper.f300301e + '.', null);
                ViewGroup.LayoutParams layoutParams = viewFindViewWithTag.getLayoutParams();
                layoutParams.width = i16;
                layoutParams.height = i17;
                viewFindViewWithTag.setLayoutParams(layoutParams);
                viewFindViewWithTag.requestLayout();
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                m2.s(surfaceViewSwitchHelper.b(), "onSurfaceViewSizeChange ignore captureBitmap:" + surfaceViewSwitchHelper.f300301e + '.', null);
            }
        }
    }
}
