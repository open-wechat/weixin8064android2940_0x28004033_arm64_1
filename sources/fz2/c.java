package fz2;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchHeadComponent;
import com.tencent.mm.ui.widget.InputPanelLinearLayout;

/* loaded from: classes12.dex */
public final class c implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final RelativeLayout f234307a;

    /* renamed from: b, reason: collision with root package name */
    public final View f234308b;

    /* renamed from: c, reason: collision with root package name */
    public final LinearLayout f234309c;

    /* renamed from: d, reason: collision with root package name */
    public final KidsWatchHeadComponent f234310d;

    /* renamed from: e, reason: collision with root package name */
    public final ScrollView f234311e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f234312f;

    public c(RelativeLayout relativeLayout, LinearLayout linearLayout, View view, LinearLayout linearLayout2, KidsWatchHeadComponent kidsWatchHeadComponent, InputPanelLinearLayout inputPanelLinearLayout, RelativeLayout relativeLayout2, ScrollView scrollView, TextView textView) {
        this.f234307a = relativeLayout;
        this.f234308b = view;
        this.f234309c = linearLayout2;
        this.f234310d = kidsWatchHeadComponent;
        this.f234311e = scrollView;
        this.f234312f = textView;
    }

    @Override // q5.a
    public View h() {
        return this.f234307a;
    }
}
