package ai1;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.plugin.ball.appbrand.FloatBallVideoPanelView;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes13.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FloatBallVideoPanelView f3646d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f3647e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(FloatBallVideoPanelView floatBallVideoPanelView, Bitmap bitmap) {
        super(0);
        this.f3646d = floatBallVideoPanelView;
        this.f3647e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        FloatBallVideoPanelView floatBallVideoPanelView = this.f3646d;
        ImageView imageView = floatBallVideoPanelView.f87563d;
        if (imageView != null) {
            imageView.setImageBitmap(this.f3647e);
        }
        ImageView imageView2 = floatBallVideoPanelView.f87564e;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        return f0.f319900a;
    }
}
