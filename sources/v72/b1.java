package v72;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class b1 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f379651a;

    /* renamed from: b, reason: collision with root package name */
    public final p0 f379652b;

    /* renamed from: c, reason: collision with root package name */
    public final WeImageView f379653c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f379654d;

    public b1(ConstraintLayout constraintLayout, p0 p0Var, WeImageView weImageView, TextView textView) {
        this.f379651a = constraintLayout;
        this.f379652b = p0Var;
        this.f379653c = weImageView;
        this.f379654d = textView;
    }

    public static b1 a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z16) {
        View viewInflate = layoutInflater.inflate(R.layout.dku, viewGroup, false);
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
                    return new b1((ConstraintLayout) viewInflate, p0VarA, weImageView, textView);
                }
            }
            i16 = i17;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i16)));
    }

    @Override // q5.a
    public View h() {
        return this.f379651a;
    }
}
