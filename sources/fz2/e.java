package fz2;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchHeadComponent;
import com.tencent.mm.ui.widget.InputPanelLinearLayout;

/* loaded from: classes12.dex */
public final class e implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final RelativeLayout f234316a;

    /* renamed from: b, reason: collision with root package name */
    public final KidsWatchHeadComponent f234317b;

    /* renamed from: c, reason: collision with root package name */
    public final Button f234318c;

    /* renamed from: d, reason: collision with root package name */
    public final LinearLayout f234319d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f234320e;

    /* renamed from: f, reason: collision with root package name */
    public final View f234321f;

    public e(RelativeLayout relativeLayout, LinearLayout linearLayout, KidsWatchHeadComponent kidsWatchHeadComponent, InputPanelLinearLayout inputPanelLinearLayout, RelativeLayout relativeLayout2, Button button, LinearLayout linearLayout2, TextView textView, View view) {
        this.f234316a = relativeLayout;
        this.f234317b = kidsWatchHeadComponent;
        this.f234318c = button;
        this.f234319d = linearLayout2;
        this.f234320e = textView;
        this.f234321f = view;
    }

    @Override // q5.a
    public View h() {
        return this.f234316a;
    }
}
