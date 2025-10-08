package v72;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class e implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f379678a;

    /* renamed from: b, reason: collision with root package name */
    public final TextView f379679b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f379680c;

    public e(ConstraintLayout constraintLayout, TextView textView, TextView textView2, LinearLayout linearLayout, TextView textView3, WeImageView weImageView, TextView textView4) {
        this.f379678a = constraintLayout;
        this.f379679b = textView;
        this.f379680c = textView2;
    }

    @Override // q5.a
    public View h() {
        return this.f379678a;
    }
}
