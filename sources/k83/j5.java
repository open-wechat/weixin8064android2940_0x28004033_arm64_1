package k83;

import com.tencent.mm.plugin.multitalk.ui.widget.ScreenCastBigView;

/* loaded from: classes12.dex */
public final class j5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScreenCastBigView f287477d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j5(ScreenCastBigView screenCastBigView) {
        super(0);
        this.f287477d = screenCastBigView;
    }

    @Override // di5.a
    public Object invoke() {
        ScreenCastBigView screenCastBigView = this.f287477d;
        if (screenCastBigView.f141548e == 1) {
            screenCastBigView.d();
        }
        screenCastBigView.getVideoView().setOnFrame(i5.f287449d);
        return oh5.f0.f319900a;
    }
}
