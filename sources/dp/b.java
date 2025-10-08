package dp;

import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* loaded from: classes3.dex */
public final class b implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final FrameLayout f215210a;

    /* renamed from: b, reason: collision with root package name */
    public final FrameLayout f215211b;

    /* renamed from: c, reason: collision with root package name */
    public final Button f215212c;

    /* renamed from: d, reason: collision with root package name */
    public final LinearLayout f215213d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f215214e;

    /* renamed from: f, reason: collision with root package name */
    public final RelativeLayout f215215f;

    public b(FrameLayout frameLayout, FrameLayout frameLayout2, Button button, LinearLayout linearLayout, TextView textView, RelativeLayout relativeLayout) {
        this.f215210a = frameLayout;
        this.f215211b = frameLayout2;
        this.f215212c = button;
        this.f215213d = linearLayout;
        this.f215214e = textView;
        this.f215215f = relativeLayout;
    }

    @Override // q5.a
    public View h() {
        return this.f215210a;
    }
}
