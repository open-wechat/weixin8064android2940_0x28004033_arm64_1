package v72;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class b implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final LinearLayout f379641a;

    /* renamed from: b, reason: collision with root package name */
    public final WeImageView f379642b;

    /* renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f379643c;

    /* renamed from: d, reason: collision with root package name */
    public final WeImageView f379644d;

    /* renamed from: e, reason: collision with root package name */
    public final ConstraintLayout f379645e;

    public b(LinearLayout linearLayout, WeImageView weImageView, ConstraintLayout constraintLayout, TextView textView, WeImageView weImageView2, ConstraintLayout constraintLayout2) {
        this.f379641a = linearLayout;
        this.f379642b = weImageView;
        this.f379643c = constraintLayout;
        this.f379644d = weImageView2;
        this.f379645e = constraintLayout2;
    }

    @Override // q5.a
    public View h() {
        return this.f379641a;
    }
}
