package ai1;

import ah0.v;
import android.graphics.Bitmap;
import com.tencent.mm.plugin.ball.appbrand.FloatBallVideoPanelView;
import com.tencent.mm.sdk.platformtools.x;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes13.dex */
public final class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f3648d;

    /* renamed from: e */
    public final /* synthetic */ FloatBallVideoPanelView f3649e;

    public c(String str, FloatBallVideoPanelView floatBallVideoPanelView) {
        this.f3648d = str;
        this.f3649e = floatBallVideoPanelView;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        FloatBallVideoPanelView floatBallVideoPanelView = this.f3649e;
        Bitmap bitmapE0 = x.e0(this.f3648d, floatBallVideoPanelView.f87569m, floatBallVideoPanelView.f87568i, 0.0f);
        if (bitmapE0 != null) {
            v.V(new b(floatBallVideoPanelView, bitmapE0));
        }
    }
}
