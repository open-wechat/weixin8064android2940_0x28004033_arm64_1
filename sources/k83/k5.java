package k83;

import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.plugin.multitalk.ui.widget.ScreenCastBigView;

/* loaded from: classes12.dex */
public final class k5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScreenCastBigView f287485d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f287486e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f287487f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ImageView f287488g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5(ScreenCastBigView screenCastBigView, View view, boolean z16, ImageView imageView) {
        super(0);
        this.f287485d = screenCastBigView;
        this.f287486e = view;
        this.f287487f = z16;
        this.f287488g = imageView;
    }

    @Override // di5.a
    public Object invoke() {
        ScreenCastBigView screenCastBigView = this.f287485d;
        screenCastBigView.getMaskView().setVisibility(0);
        View view = this.f287486e;
        screenCastBigView.f141551h = view;
        screenCastBigView.f141548e = this.f287487f ? 2 : 1;
        screenCastBigView.addView(view, new FrameLayout.LayoutParams(-2, -2, 17));
        ImageView imageView = this.f287488g;
        if (imageView.getBackground() instanceof AnimationDrawable) {
            Drawable background = imageView.getBackground();
            kotlin.jvm.internal.o.e(background, "null cannot be cast to non-null type android.graphics.drawable.AnimationDrawable");
            ((AnimationDrawable) background).start();
        }
        return oh5.f0.f319900a;
    }
}
