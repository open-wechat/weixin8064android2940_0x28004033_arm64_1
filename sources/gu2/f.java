package gu2;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;

/* loaded from: classes9.dex */
public final class f implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final RelativeLayout f256133a;

    /* renamed from: b, reason: collision with root package name */
    public final TextView f256134b;

    /* renamed from: c, reason: collision with root package name */
    public final MMRoundCornerImageView f256135c;

    /* renamed from: d, reason: collision with root package name */
    public final RelativeLayout f256136d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f256137e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f256138f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f256139g;

    public f(RelativeLayout relativeLayout, TextView textView, MMRoundCornerImageView mMRoundCornerImageView, RelativeLayout relativeLayout2, TextView textView2, TextView textView3, TextView textView4) {
        this.f256133a = relativeLayout;
        this.f256134b = textView;
        this.f256135c = mMRoundCornerImageView;
        this.f256136d = relativeLayout2;
        this.f256137e = textView2;
        this.f256138f = textView3;
        this.f256139g = textView4;
    }

    @Override // q5.a
    public View h() {
        return this.f256133a;
    }
}
