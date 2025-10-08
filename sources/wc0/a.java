package wc0;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;

/* loaded from: classes9.dex */
public final class a implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final LinearLayout f390419a;

    /* renamed from: b, reason: collision with root package name */
    public final LinearLayout f390420b;

    /* renamed from: c, reason: collision with root package name */
    public final SeekBar f390421c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f390422d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f390423e;

    public a(LinearLayout linearLayout, LinearLayout linearLayout2, SeekBar seekBar, TextView textView, TextView textView2) {
        this.f390419a = linearLayout;
        this.f390420b = linearLayout2;
        this.f390421c = seekBar;
        this.f390422d = textView;
        this.f390423e = textView2;
    }

    @Override // q5.a
    public View h() {
        return this.f390419a;
    }
}
