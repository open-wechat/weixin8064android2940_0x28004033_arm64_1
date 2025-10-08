package dp;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes.dex */
public final class d implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f215239a;

    /* renamed from: b, reason: collision with root package name */
    public final TextView f215240b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f215241c;

    /* renamed from: d, reason: collision with root package name */
    public final Button f215242d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f215243e;

    public d(ConstraintLayout constraintLayout, TextView textView, TextView textView2, ConstraintLayout constraintLayout2, Button button, ImageView imageView) {
        this.f215239a = constraintLayout;
        this.f215240b = textView;
        this.f215241c = textView2;
        this.f215242d = button;
        this.f215243e = imageView;
    }

    @Override // q5.a
    public View h() {
        return this.f215239a;
    }
}
