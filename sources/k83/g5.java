package k83;

import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.ui.widget.ScreenCastBigView;

/* loaded from: classes12.dex */
public final class g5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScreenCastBigView f287416d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g5(ScreenCastBigView screenCastBigView) {
        super(0);
        this.f287416d = screenCastBigView;
    }

    @Override // di5.a
    public Object invoke() {
        ScreenCastBigView screenCastBigView = this.f287416d;
        View view = screenCastBigView.f141551h;
        ImageView imageView = view != null ? (ImageView) view.findViewById(R.id.jw5) : null;
        if ((imageView != null ? imageView.getBackground() : null) instanceof AnimationDrawable) {
            Drawable background = imageView.getBackground();
            kotlin.jvm.internal.o.e(background, "null cannot be cast to non-null type android.graphics.drawable.AnimationDrawable");
            ((AnimationDrawable) background).stop();
        }
        screenCastBigView.removeView(screenCastBigView.f141551h);
        screenCastBigView.getMaskView().setVisibility(8);
        screenCastBigView.f141551h = null;
        screenCastBigView.f141548e = 0;
        return oh5.f0.f319900a;
    }
}
