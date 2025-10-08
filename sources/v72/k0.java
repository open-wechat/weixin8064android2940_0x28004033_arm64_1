package v72;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class k0 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f379797a;

    /* renamed from: b, reason: collision with root package name */
    public final View f379798b;

    public k0(ConstraintLayout constraintLayout, WeImageView weImageView, View view, TextView textView) {
        this.f379797a = constraintLayout;
        this.f379798b = view;
    }

    @Override // q5.a
    public View h() {
        return this.f379797a;
    }
}
