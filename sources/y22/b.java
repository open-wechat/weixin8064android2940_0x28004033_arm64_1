package y22;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;

/* loaded from: classes2.dex */
public final class b extends b22.k {

    /* renamed from: q, reason: collision with root package name */
    public final int f428785q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f428785q = is4.a.b(activity, 260);
    }

    @Override // b22.k
    public void K3(boolean z16) throws Resources.NotFoundException {
        RoundCornerRelativeLayout roundCornerRelativeLayout;
        super.K3(z16);
        View viewFindViewById = getActivity().findViewById(R.id.f39275h0);
        Object layoutParams = viewFindViewById != null ? viewFindViewById.getLayoutParams() : null;
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.gravity = 17;
            layoutParams2.setMarginStart(0);
            layoutParams2.leftMargin = 0;
            viewFindViewById.setLayoutParams(layoutParams2);
        }
        if (!o1() || (roundCornerRelativeLayout = (RoundCornerRelativeLayout) getContext().findViewById(R.id.cje)) == null) {
            return;
        }
        float dimension = getContext().getResources().getDimension(R.dimen.f36490c9);
        roundCornerRelativeLayout.c(dimension, dimension, 0.0f, 0.0f);
        roundCornerRelativeLayout.setBackgroundResource(R.color.aaw);
        int dimensionPixelSize = getActivity().getResources().getDimensionPixelSize(R.dimen.f36438ay) + nk.h(getActivity());
        ViewGroup.LayoutParams layoutParams3 = roundCornerRelativeLayout.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams3)).topMargin = (this.f428785q - dimensionPixelSize) - ((int) dimension);
        ViewGroup viewGroup = this.f11274i;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    @Override // b22.k
    public int L3(int i16) {
        return this.f428785q;
    }
}
