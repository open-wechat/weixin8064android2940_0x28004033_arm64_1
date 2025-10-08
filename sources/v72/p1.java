package v72;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public final class p1 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final RelativeLayout f379927a;

    public p1(RelativeLayout relativeLayout, ImageView imageView, TextView textView, FrameLayout frameLayout, RelativeLayout relativeLayout2, ImageView imageView2) {
        this.f379927a = relativeLayout;
    }

    public static p1 a(View view) {
        int i16 = R.id.agx;
        ImageView imageView = (ImageView) q5.b.a(view, R.id.agx);
        if (imageView != null) {
            i16 = R.id.cjn;
            TextView textView = (TextView) q5.b.a(view, R.id.cjn);
            if (textView != null) {
                i16 = R.id.fqf;
                FrameLayout frameLayout = (FrameLayout) q5.b.a(view, R.id.fqf);
                if (frameLayout != null) {
                    RelativeLayout relativeLayout = (RelativeLayout) view;
                    i16 = R.id.p8g;
                    ImageView imageView2 = (ImageView) q5.b.a(view, R.id.p8g);
                    if (imageView2 != null) {
                        return new p1(relativeLayout, imageView, textView, frameLayout, relativeLayout, imageView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i16)));
    }

    @Override // q5.a
    public View h() {
        return this.f379927a;
    }
}
