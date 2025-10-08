package v72;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class q0 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final LinearLayout f379929a;

    public q0(LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2) {
        this.f379929a = linearLayout;
    }

    public static q0 a(View view) {
        TextView textView = (TextView) q5.b.a(view, R.id.rhb);
        if (textView == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.rhb)));
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return new q0(linearLayout, textView, linearLayout);
    }

    @Override // q5.a
    public View h() {
        return this.f379929a;
    }
}
