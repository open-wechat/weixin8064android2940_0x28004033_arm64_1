package v72;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class z implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final LinearLayout f380000a;

    /* renamed from: b, reason: collision with root package name */
    public final WeImageView f380001b;

    /* renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f380002c;

    /* renamed from: d, reason: collision with root package name */
    public final WeImageView f380003d;

    /* renamed from: e, reason: collision with root package name */
    public final ConstraintLayout f380004e;

    public z(LinearLayout linearLayout, WeImageView weImageView, ConstraintLayout constraintLayout, WeImageView weImageView2, ConstraintLayout constraintLayout2, TextView textView) {
        this.f380000a = linearLayout;
        this.f380001b = weImageView;
        this.f380002c = constraintLayout;
        this.f380003d = weImageView2;
        this.f380004e = constraintLayout2;
    }

    @Override // q5.a
    public View h() {
        return this.f380000a;
    }
}
