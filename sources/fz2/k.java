package fz2;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchHeadComponent;
import com.tencent.mm.ui.widget.InputPanelLinearLayout;

/* loaded from: classes12.dex */
public final class k implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final RelativeLayout f234369a;

    /* renamed from: b, reason: collision with root package name */
    public final LinearLayout f234370b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f234371c;

    /* renamed from: d, reason: collision with root package name */
    public final Button f234372d;

    /* renamed from: e, reason: collision with root package name */
    public final KidsWatchHeadComponent f234373e;

    /* renamed from: f, reason: collision with root package name */
    public final LinearLayout f234374f;

    public k(RelativeLayout relativeLayout, LinearLayout linearLayout, TextView textView, Button button, KidsWatchHeadComponent kidsWatchHeadComponent, InputPanelLinearLayout inputPanelLinearLayout, RelativeLayout relativeLayout2, LinearLayout linearLayout2) {
        this.f234369a = relativeLayout;
        this.f234370b = linearLayout;
        this.f234371c = textView;
        this.f234372d = button;
        this.f234373e = kidsWatchHeadComponent;
        this.f234374f = linearLayout2;
    }

    @Override // q5.a
    public View h() {
        return this.f234369a;
    }
}
