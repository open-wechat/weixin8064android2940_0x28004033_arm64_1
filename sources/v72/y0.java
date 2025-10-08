package v72;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.ratio.RatioLayout;

/* loaded from: classes3.dex */
public final class y0 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final LinearLayout f379994a;

    /* renamed from: b, reason: collision with root package name */
    public final RatioLayout f379995b;

    /* renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f379996c;

    /* renamed from: d, reason: collision with root package name */
    public final WeImageView f379997d;

    /* renamed from: e, reason: collision with root package name */
    public final ConstraintLayout f379998e;

    /* renamed from: f, reason: collision with root package name */
    public final WeImageView f379999f;

    public y0(LinearLayout linearLayout, RoundCornerRelativeLayout roundCornerRelativeLayout, RatioLayout ratioLayout, ConstraintLayout constraintLayout, WeImageView weImageView, TextView textView, TextView textView2, ConstraintLayout constraintLayout2, WeImageView weImageView2, TextView textView3, TextView textView4, LinearLayout linearLayout2, NestedScrollView nestedScrollView) {
        this.f379994a = linearLayout;
        this.f379995b = ratioLayout;
        this.f379996c = constraintLayout;
        this.f379997d = weImageView;
        this.f379998e = constraintLayout2;
        this.f379999f = weImageView2;
    }

    @Override // q5.a
    public View h() {
        return this.f379994a;
    }
}
