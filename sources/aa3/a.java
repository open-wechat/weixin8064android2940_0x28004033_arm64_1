package aa3;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;

/* loaded from: classes9.dex */
public final class a implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final LinearLayout f2064a;

    /* renamed from: b, reason: collision with root package name */
    public final TextView f2065b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f2066c;

    /* renamed from: d, reason: collision with root package name */
    public final View f2067d;

    /* renamed from: e, reason: collision with root package name */
    public final SeekBar f2068e;

    public a(LinearLayout linearLayout, TextView textView, TextView textView2, View view, SeekBar seekBar) {
        this.f2064a = linearLayout;
        this.f2065b = textView;
        this.f2066c = textView2;
        this.f2067d = view;
        this.f2068e = seekBar;
    }

    @Override // q5.a
    public View h() {
        return this.f2064a;
    }
}
