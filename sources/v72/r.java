package v72;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class r implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final RelativeLayout f379931a;

    public r(RelativeLayout relativeLayout, FrameLayout frameLayout, TextView textView, FrameLayout frameLayout2, RelativeLayout relativeLayout2) {
        this.f379931a = relativeLayout;
    }

    public static r a(View view) {
        int i16 = R.id.f39782v5;
        FrameLayout frameLayout = (FrameLayout) q5.b.a(view, R.id.f39782v5);
        if (frameLayout != null) {
            i16 = R.id.cjn;
            TextView textView = (TextView) q5.b.a(view, R.id.cjn);
            if (textView != null) {
                i16 = R.id.f41244f84;
                FrameLayout frameLayout2 = (FrameLayout) q5.b.a(view, R.id.f41244f84);
                if (frameLayout2 != null) {
                    RelativeLayout relativeLayout = (RelativeLayout) view;
                    return new r(relativeLayout, frameLayout, textView, frameLayout2, relativeLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i16)));
    }

    @Override // q5.a
    public View h() {
        return this.f379931a;
    }
}
