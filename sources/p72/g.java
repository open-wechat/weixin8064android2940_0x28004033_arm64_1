package p72;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ScreenShotView;

/* loaded from: classes.dex */
public final class g implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ScreenShotView f325608a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f325609b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f325610c;

    public g(ScreenShotView screenShotView, boolean z16, float f16) {
        this.f325608a = screenShotView;
        this.f325609b = z16;
        this.f325610c = f16;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ah0.v.V(new f(this.f325608a, (Bitmap) obj, this.f325609b, this.f325610c, r2.getWidth() / r2.getHeight()));
    }
}
