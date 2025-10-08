package gu2;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

/* loaded from: classes9.dex */
public final class c implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final FrameLayout f256121a;

    /* renamed from: b, reason: collision with root package name */
    public final ImageView f256122b;

    /* renamed from: c, reason: collision with root package name */
    public final LinearLayout f256123c;

    public c(FrameLayout frameLayout, ImageView imageView, ProgressBar progressBar, TextView textView, LinearLayout linearLayout) {
        this.f256121a = frameLayout;
        this.f256122b = imageView;
        this.f256123c = linearLayout;
    }

    @Override // q5.a
    public View h() {
        return this.f256121a;
    }
}
