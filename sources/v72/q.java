package v72;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;

/* loaded from: classes10.dex */
public final class q implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final RelativeLayout f379928a;

    public q(RelativeLayout relativeLayout, FrameLayout frameLayout, ImageView imageView, TextView textView, FrameLayout frameLayout2, RelativeLayout relativeLayout2, MMRoundCornerImageView mMRoundCornerImageView) {
        this.f379928a = relativeLayout;
    }

    public static q a(View view) {
        int i16 = R.id.f39782v5;
        FrameLayout frameLayout = (FrameLayout) q5.b.a(view, R.id.f39782v5);
        if (frameLayout != null) {
            i16 = R.id.agx;
            ImageView imageView = (ImageView) q5.b.a(view, R.id.agx);
            if (imageView != null) {
                i16 = R.id.cjn;
                TextView textView = (TextView) q5.b.a(view, R.id.cjn);
                if (textView != null) {
                    i16 = R.id.f41244f84;
                    FrameLayout frameLayout2 = (FrameLayout) q5.b.a(view, R.id.f41244f84);
                    if (frameLayout2 != null) {
                        RelativeLayout relativeLayout = (RelativeLayout) view;
                        i16 = R.id.f42749l75;
                        MMRoundCornerImageView mMRoundCornerImageView = (MMRoundCornerImageView) q5.b.a(view, R.id.f42749l75);
                        if (mMRoundCornerImageView != null) {
                            return new q(relativeLayout, frameLayout, imageView, textView, frameLayout2, relativeLayout, mMRoundCornerImageView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i16)));
    }

    @Override // q5.a
    public View h() {
        return this.f379928a;
    }
}
