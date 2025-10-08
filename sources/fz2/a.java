package fz2;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.ui.widget.RoundCornerImageView;

/* loaded from: classes12.dex */
public final class a implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final LinearLayout f234296a;

    /* renamed from: b, reason: collision with root package name */
    public final RoundCornerImageView f234297b;

    /* renamed from: c, reason: collision with root package name */
    public final LinearLayout f234298c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f234299d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f234300e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f234301f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f234302g;

    public a(LinearLayout linearLayout, RoundCornerImageView roundCornerImageView, LinearLayout linearLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.f234296a = linearLayout;
        this.f234297b = roundCornerImageView;
        this.f234298c = linearLayout2;
        this.f234299d = textView;
        this.f234300e = textView2;
        this.f234301f = textView3;
        this.f234302g = textView4;
    }

    @Override // q5.a
    public View h() {
        return this.f234296a;
    }
}
