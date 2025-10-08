package l54;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* loaded from: classes9.dex */
public final class d implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final LinearLayout f296056a;

    /* renamed from: b, reason: collision with root package name */
    public final ImageView f296057b;

    /* renamed from: c, reason: collision with root package name */
    public final Button f296058c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f296059d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f296060e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f296061f;

    public d(LinearLayout linearLayout, ImageView imageView, Button button, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.f296056a = linearLayout;
        this.f296057b = imageView;
        this.f296058c = button;
        this.f296059d = textView;
        this.f296060e = textView2;
        this.f296061f = textView3;
    }

    @Override // q5.a
    public View h() {
        return this.f296056a;
    }
}
