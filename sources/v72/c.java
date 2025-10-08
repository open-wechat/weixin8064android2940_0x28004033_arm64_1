package v72;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class c implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f379655a;

    /* renamed from: b, reason: collision with root package name */
    public final TextView f379656b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f379657c;

    public c(ConstraintLayout constraintLayout, TextView textView, TextView textView2, LinearLayout linearLayout, WeImageView weImageView, TextView textView3) {
        this.f379655a = constraintLayout;
        this.f379656b = textView;
        this.f379657c = textView2;
    }

    @Override // q5.a
    public View h() {
        return this.f379655a;
    }
}
