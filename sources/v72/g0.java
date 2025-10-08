package v72;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class g0 implements q5.a {

    /* renamed from: a */
    public final ConstraintLayout f379720a;

    /* renamed from: b */
    public final p0 f379721b;

    /* renamed from: c */
    public final WeImageView f379722c;

    /* renamed from: d */
    public final TextView f379723d;

    public g0(ConstraintLayout constraintLayout, p0 p0Var, WeImageView weImageView, TextView textView) {
        this.f379720a = constraintLayout;
        this.f379721b = p0Var;
        this.f379722c = weImageView;
        this.f379723d = textView;
    }

    public static g0 a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z16) {
        View viewInflate = layoutInflater.inflate(R.layout.aup, viewGroup, false);
        if (z16) {
            viewGroup.addView(viewInflate);
        }
        int i16 = R.id.qrl;
        View viewA = q5.b.a(viewInflate, R.id.qrl);
        if (viewA != null) {
            p0 p0VarA = p0.a(viewA);
            int i17 = R.id.h5x;
            WeImageView weImageView = (WeImageView) q5.b.a(viewInflate, R.id.h5x);
            if (weImageView != null) {
                i17 = R.id.o3b;
                TextView textView = (TextView) q5.b.a(viewInflate, R.id.o3b);
                if (textView != null) {
                    return new g0((ConstraintLayout) viewInflate, p0VarA, weImageView, textView);
                }
            }
            i16 = i17;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i16)));
    }

    @Override // q5.a
    public View h() {
        return this.f379720a;
    }
}
