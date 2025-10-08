package ki1;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.ball.view.FloatBallBlurView;

/* loaded from: classes13.dex */
public final class l0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FloatBallBlurView f289803d;

    /* renamed from: e */
    public final /* synthetic */ Bitmap f289804e;

    /* renamed from: f */
    public final /* synthetic */ String f289805f;

    public l0(FloatBallBlurView floatBallBlurView, Bitmap bitmap, String str) {
        this.f289803d = floatBallBlurView;
        this.f289804e = bitmap;
        this.f289805f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = FloatBallBlurView.f88042p;
        this.f289803d.c(this.f289804e, this.f289805f);
    }
}
