package oq3;

import android.util.DisplayMetrics;
import android.view.View;
import com.tencent.mm.plugin.sight.decode.ui.VideoPlayView;
import com.tencent.mm.pluginsdk.ui.tools.VideoSightView;
import com.tencent.mm.pluginsdk.ui.tools.w3;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes4.dex */
public class u implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ VideoPlayView f321448d;

    public u(VideoPlayView videoPlayView) {
        this.f321448d = videoPlayView;
    }

    @Override // java.lang.Runnable
    public void run() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        VideoPlayView videoPlayView = this.f321448d;
        if (videoPlayView.getContext() instanceof MMActivity) {
            ((MMActivity) videoPlayView.getContext()).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            w3 w3Var = videoPlayView.f152761m;
            if (w3Var instanceof VideoSightView) {
                ((VideoSightView) w3Var).setDrawableWidth(displayMetrics.widthPixels);
            }
        }
        ((View) videoPlayView.f152761m).requestLayout();
        ((View) videoPlayView.f152761m).postInvalidate();
    }
}
