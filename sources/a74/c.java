package a74;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.thumbplayer.render.MMSurfaceViewRender;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes4.dex */
public final class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MMSurfaceViewRender f1478d;

    /* renamed from: e */
    public final /* synthetic */ int[] f1479e;

    public c(MMSurfaceViewRender mMSurfaceViewRender, int[] iArr) {
        this.f1478d = mMSurfaceViewRender;
        this.f1479e = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f0 f0Var;
        h surfaceViewSwitchHelper = this.f1478d.getSurfaceViewSwitchHelper();
        if (surfaceViewSwitchHelper != null) {
            int[] iArr = this.f1479e;
            int i16 = iArr[0];
            int i17 = iArr[1];
            View viewFindViewWithTag = surfaceViewSwitchHelper.f1488a.findViewWithTag("MMSurfaceViewSwitchHelper.COVER_VIEW");
            if (viewFindViewWithTag != null) {
                m2.s(surfaceViewSwitchHelper.d(), "onSurfaceViewSizeChange [" + i16 + " x " + i17 + "] captureBitmap:" + surfaceViewSwitchHelper.f1492e + '.', null);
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
                m2.s(surfaceViewSwitchHelper.d(), "onSurfaceViewSizeChange ignore captureBitmap:" + surfaceViewSwitchHelper.f1492e + '.', null);
            }
        }
    }
}
