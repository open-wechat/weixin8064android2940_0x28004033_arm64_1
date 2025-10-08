package v72;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes.dex */
public final class d implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f379669a;

    /* renamed from: b, reason: collision with root package name */
    public final TextView f379670b;

    /* renamed from: c, reason: collision with root package name */
    public final MMNeat7extView f379671c;

    public d(ConstraintLayout constraintLayout, TextView textView, MMNeat7extView mMNeat7extView, FrameLayout frameLayout, TextView textView2) {
        this.f379669a = constraintLayout;
        this.f379670b = textView;
        this.f379671c = mMNeat7extView;
    }

    @Override // q5.a
    public View h() {
        return this.f379669a;
    }
}
