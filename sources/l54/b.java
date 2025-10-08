package l54;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* loaded from: classes9.dex */
public final class b implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final RelativeLayout f296044a;

    /* renamed from: b, reason: collision with root package name */
    public final ImageView f296045b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f296046c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f296047d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f296048e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f296049f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f296050g;

    public b(RelativeLayout relativeLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.f296044a = relativeLayout;
        this.f296045b = imageView;
        this.f296046c = textView;
        this.f296047d = textView2;
        this.f296048e = textView3;
        this.f296049f = textView4;
        this.f296050g = textView5;
    }

    @Override // q5.a
    public View h() {
        return this.f296044a;
    }
}
