package y62;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.xb0;

/* loaded from: classes3.dex */
public final class n6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j7 f431320d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n6(j7 j7Var) {
        super(0);
        this.f431320d = j7Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup viewGroup;
        int dimensionPixelOffset;
        int iC;
        j7 j7Var = this.f431320d;
        if (j7Var.I3()) {
            View view = j7Var.f430972o;
            Object layoutParams = view != null ? view.getLayoutParams() : null;
            marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            md2.k4 k4Var = md2.k4.f304092a;
            int dimensionPixelOffset2 = (!k4Var.C1(j7Var.getStore().getLiveRoomData()) || js4.e.f284028g > 1.0f) ? j7Var.B3().getResources().getDimensionPixelOffset(R.dimen.f36548dt) : j7Var.B3().getResources().getDimensionPixelOffset(R.dimen.f36488c7);
            int dimensionPixelOffset3 = (!k4Var.C1(j7Var.getStore().getLiveRoomData()) || js4.e.f284028g <= 1.0f) ? j7Var.B3().getResources().getDimensionPixelOffset(R.dimen.f36506cn) : j7Var.B3().getResources().getDimensionPixelOffset(R.dimen.f36466bo);
            xb0 xb0Var = (xb0) j7Var.E3(xb0.class);
            int width = dimensionPixelOffset3 + ((xb0Var == null || (viewGroup = xb0Var.f3734d) == null) ? 0 : viewGroup.getWidth());
            if (marginLayoutParams != null) {
                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, width, dimensionPixelOffset2);
                View view2 = j7Var.f430972o;
                if (view2 != null) {
                    view2.setLayoutParams(marginLayoutParams);
                }
            }
        } else {
            View view3 = j7Var.f430972o;
            Object layoutParams2 = view3 != null ? view3.getLayoutParams() : null;
            marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (md2.k4.f304092a.C1(j7Var.getStore().getLiveRoomData())) {
                dimensionPixelOffset = j7Var.B3().getResources().getDimensionPixelOffset(R.dimen.f36488c7);
                iC = com.tencent.mm.ui.nk.c(j7Var.B3());
            } else {
                dimensionPixelOffset = j7Var.B3().getResources().getDimensionPixelOffset(R.dimen.f36548dt);
                iC = com.tencent.mm.ui.nk.c(j7Var.B3());
            }
            int i16 = dimensionPixelOffset + iC;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, i16);
                View view4 = j7Var.f430972o;
                if (view4 != null) {
                    view4.setLayoutParams(marginLayoutParams);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
