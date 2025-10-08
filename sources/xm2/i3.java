package xm2;

import android.widget.ImageView;
import com.tencent.mm.plugin.finder.video.FinderLivePlayView;

/* loaded from: classes9.dex */
public final class i3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f424947d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLivePlayView f424948e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(boolean z16, FinderLivePlayView finderLivePlayView) {
        super(0);
        this.f424947d = z16;
        this.f424948e = finderLivePlayView;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f424947d;
        float f16 = !z16 ? 1.0f : 0.0f;
        FinderLivePlayView finderLivePlayView = this.f424948e;
        ImageView imageView = finderLivePlayView.f122833o;
        if (!kotlin.jvm.internal.o.a(imageView != null ? Float.valueOf(imageView.getAlpha()) : null, f16)) {
            finderLivePlayView.V("set coverImage alpha:" + f16);
            ImageView imageView2 = finderLivePlayView.f122833o;
            if (imageView2 != null) {
                imageView2.setAlpha(f16);
            }
        }
        finderLivePlayView.b0(z16);
        return oh5.f0.f319900a;
    }
}
