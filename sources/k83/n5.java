package k83;

import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.plugin.multitalk.ui.widget.ScreenCastBigView;

/* loaded from: classes12.dex */
public final class n5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScreenCastBigView f287530d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f287531e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5(ScreenCastBigView screenCastBigView, TextView textView) {
        super(0);
        this.f287530d = screenCastBigView;
        this.f287531e = textView;
    }

    @Override // di5.a
    public Object invoke() {
        ScreenCastBigView screenCastBigView = this.f287530d;
        screenCastBigView.getMaskView().setVisibility(0);
        TextView textView = this.f287531e;
        screenCastBigView.f141551h = textView;
        screenCastBigView.f141548e = 3;
        screenCastBigView.addView(textView, new FrameLayout.LayoutParams(-2, -2, 17));
        return oh5.f0.f319900a;
    }
}
