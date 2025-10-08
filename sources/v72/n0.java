package v72;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.ui.widget.RoundCornerConstraintLayout;

/* loaded from: classes3.dex */
public final class n0 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final RoundCornerConstraintLayout f379886a;

    /* renamed from: b, reason: collision with root package name */
    public final w f379887b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f379888c;

    /* renamed from: d, reason: collision with root package name */
    public final FrameLayout f379889d;

    /* renamed from: e, reason: collision with root package name */
    public final d0 f379890e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f379891f;

    /* renamed from: g, reason: collision with root package name */
    public final View f379892g;

    /* renamed from: h, reason: collision with root package name */
    public final ConstraintLayout f379893h;

    public n0(RoundCornerConstraintLayout roundCornerConstraintLayout, w wVar, TextView textView, FrameLayout frameLayout, d0 d0Var, q0 q0Var, RoundCornerConstraintLayout roundCornerConstraintLayout2, TextView textView2, View view, ConstraintLayout constraintLayout) {
        this.f379886a = roundCornerConstraintLayout;
        this.f379887b = wVar;
        this.f379888c = textView;
        this.f379889d = frameLayout;
        this.f379890e = d0Var;
        this.f379891f = textView2;
        this.f379892g = view;
        this.f379893h = constraintLayout;
    }

    @Override // q5.a
    public View h() {
        return this.f379886a;
    }
}
