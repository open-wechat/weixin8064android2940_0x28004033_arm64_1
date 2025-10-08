package fz2;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchHeadComponent;

/* loaded from: classes12.dex */
public final class f implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final RelativeLayout f234322a;

    /* renamed from: b, reason: collision with root package name */
    public final LinearLayout f234323b;

    /* renamed from: c, reason: collision with root package name */
    public final KidsWatchHeadComponent f234324c;

    public f(RelativeLayout relativeLayout, LinearLayout linearLayout, KidsWatchHeadComponent kidsWatchHeadComponent, RelativeLayout relativeLayout2, TextView textView) {
        this.f234322a = relativeLayout;
        this.f234323b = linearLayout;
        this.f234324c = kidsWatchHeadComponent;
    }

    @Override // q5.a
    public View h() {
        return this.f234322a;
    }
}
