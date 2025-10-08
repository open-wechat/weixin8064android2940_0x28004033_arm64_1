package v72;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class q1 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final RelativeLayout f379930a;

    public q1(RelativeLayout relativeLayout, TextView textView, FrameLayout frameLayout, RelativeLayout relativeLayout2, ImageView imageView) {
        this.f379930a = relativeLayout;
    }

    public static q1 a(View view) {
        int i16 = R.id.cjn;
        TextView textView = (TextView) q5.b.a(view, R.id.cjn);
        if (textView != null) {
            i16 = R.id.fqf;
            FrameLayout frameLayout = (FrameLayout) q5.b.a(view, R.id.fqf);
            if (frameLayout != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i16 = R.id.p8g;
                ImageView imageView = (ImageView) q5.b.a(view, R.id.p8g);
                if (imageView != null) {
                    return new q1(relativeLayout, textView, frameLayout, relativeLayout, imageView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i16)));
    }

    @Override // q5.a
    public View h() {
        return this.f379930a;
    }
}
