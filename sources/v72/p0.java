package v72;

import android.view.View;
import android.widget.TextView;

/* loaded from: classes3.dex */
public final class p0 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f379925a;

    /* renamed from: b, reason: collision with root package name */
    public final TextView f379926b;

    public p0(TextView textView, TextView textView2) {
        this.f379925a = textView;
        this.f379926b = textView2;
    }

    public static p0 a(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new p0(textView, textView);
    }

    @Override // q5.a
    public View h() {
        return this.f379925a;
    }
}
