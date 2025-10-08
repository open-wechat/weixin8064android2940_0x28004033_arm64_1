package uk4;

import android.view.animation.Interpolator;
import com.tencent.mm.plugin.webview.ui.tools.widget.input.WebViewRedesignInputFooter;

/* loaded from: classes6.dex */
public class s implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f16) {
        if (f16 > 0.0f) {
            double d16 = f16;
            int i16 = WebViewRedesignInputFooter.A;
            if (d16 < 0.5d) {
                return 0.0f;
            }
        }
        double d17 = f16;
        int i17 = WebViewRedesignInputFooter.A;
        float f17 = 1.0f - ((float) (d17 * (1.0d - ((1.0d - d17) / 0.5d))));
        return 1.0f - (f17 * f17);
    }
}
