package xq0;

import android.content.Context;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes13.dex */
public final class da extends androidx.recyclerview.widget.l1 {

    /* renamed from: n */
    public final /* synthetic */ ea f426306n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da(ea eaVar, Context context) {
        super(context);
        this.f426306n = eaVar;
    }

    @Override // androidx.recyclerview.widget.l1, androidx.recyclerview.widget.d3
    public void e(View targetView, androidx.recyclerview.widget.e3 state, androidx.recyclerview.widget.b3 action) {
        RecyclerView.LayoutManager layoutManager;
        int[] iArrC;
        Integer numP;
        kotlin.jvm.internal.o.g(targetView, "targetView");
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        ea eaVar = this.f426306n;
        RecyclerView recyclerView = eaVar.f426340f;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (numP = ph5.z.P((iArrC = eaVar.c(layoutManager, targetView)), 0)) == null) {
            return;
        }
        int iIntValue = numP.intValue();
        Integer numP2 = ph5.z.P(iArrC, 1);
        if (numP2 != null) {
            int iIntValue2 = numP2.intValue();
            int iAbs = Math.abs(iIntValue);
            int iAbs2 = Math.abs(iIntValue2);
            if (iAbs < iAbs2) {
                iAbs = iAbs2;
            }
            int iK = k(iAbs);
            DecelerateInterpolator decelerateInterpolator = this.f7821i;
            if (iK > 0) {
                action.b(iIntValue, iIntValue2, iK, decelerateInterpolator);
            } else {
                action.b(iIntValue, iIntValue2, 1, decelerateInterpolator);
            }
        }
    }
}
