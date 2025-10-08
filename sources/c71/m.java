package c71;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.appbrand.jsapi.video.AppBrandVideoView;

/* loaded from: classes14.dex */
public class m implements j1 {

    /* renamed from: a */
    public final /* synthetic */ AppBrandVideoView f19950a;

    public m(AppBrandVideoView appBrandVideoView) {
        this.f19950a = appBrandVideoView;
    }

    public void a(int i16, int i17) {
        if (i17 <= 0) {
            return;
        }
        if (i16 < 0) {
            i16 = 0;
        }
        if (i16 > i17) {
            i16 = i17;
        }
        AppBrandVideoView appBrandVideoView = this.f19950a;
        int width = (i16 * appBrandVideoView.f78633v.getWidth()) / i17;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) appBrandVideoView.f78631u.getLayoutParams();
        layoutParams.width = width;
        appBrandVideoView.f78631u.setLayoutParams(layoutParams);
        appBrandVideoView.f78631u.requestLayout();
    }
}
