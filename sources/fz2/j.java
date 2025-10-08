package fz2;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchHeadComponent;
import com.tencent.mm.ui.widget.InputPanelLinearLayout;
import com.tencent.mm.ui.widget.RoundCornerImageView;

/* loaded from: classes12.dex */
public final class j implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final RelativeLayout f234361a;

    /* renamed from: b, reason: collision with root package name */
    public final LinearLayout f234362b;

    /* renamed from: c, reason: collision with root package name */
    public final LinearLayout f234363c;

    /* renamed from: d, reason: collision with root package name */
    public final Button f234364d;

    /* renamed from: e, reason: collision with root package name */
    public final KidsWatchHeadComponent f234365e;

    /* renamed from: f, reason: collision with root package name */
    public final RoundCornerImageView f234366f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f234367g;

    /* renamed from: h, reason: collision with root package name */
    public final Button f234368h;

    public j(RelativeLayout relativeLayout, LinearLayout linearLayout, LinearLayout linearLayout2, Button button, KidsWatchHeadComponent kidsWatchHeadComponent, InputPanelLinearLayout inputPanelLinearLayout, RelativeLayout relativeLayout2, RoundCornerImageView roundCornerImageView, TextView textView, Button button2) {
        this.f234361a = relativeLayout;
        this.f234362b = linearLayout;
        this.f234363c = linearLayout2;
        this.f234364d = button;
        this.f234365e = kidsWatchHeadComponent;
        this.f234366f = roundCornerImageView;
        this.f234367g = textView;
        this.f234368h = button2;
    }

    @Override // q5.a
    public View h() {
        return this.f234361a;
    }
}
