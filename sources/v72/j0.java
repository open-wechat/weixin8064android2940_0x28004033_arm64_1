package v72;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes14.dex */
public final class j0 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f379771a;

    /* renamed from: b, reason: collision with root package name */
    public final e1 f379772b;

    /* renamed from: c, reason: collision with root package name */
    public final WeImageView f379773c;

    /* renamed from: d, reason: collision with root package name */
    public final View f379774d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f379775e;

    public j0(ConstraintLayout constraintLayout, e1 e1Var, WeImageView weImageView, View view, TextView textView) {
        this.f379771a = constraintLayout;
        this.f379772b = e1Var;
        this.f379773c = weImageView;
        this.f379774d = view;
        this.f379775e = textView;
    }

    public static j0 a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z16) {
        View viewInflate = layoutInflater.inflate(R.layout.dru, viewGroup, false);
        if (z16) {
            viewGroup.addView(viewInflate);
        }
        int i16 = R.id.qrl;
        View viewA = q5.b.a(viewInflate, R.id.qrl);
        if (viewA != null) {
            e1 e1VarA = e1.a(viewA);
            i16 = R.id.h5x;
            WeImageView weImageView = (WeImageView) q5.b.a(viewInflate, R.id.h5x);
            if (weImageView != null) {
                i16 = R.id.f41748h62;
                View viewA2 = q5.b.a(viewInflate, R.id.f41748h62);
                if (viewA2 != null) {
                    i16 = R.id.o3b;
                    TextView textView = (TextView) q5.b.a(viewInflate, R.id.o3b);
                    if (textView != null) {
                        return new j0((ConstraintLayout) viewInflate, e1VarA, weImageView, viewA2, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i16)));
    }

    @Override // q5.a
    public View h() {
        return this.f379771a;
    }
}
