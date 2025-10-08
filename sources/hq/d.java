package hq;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b3;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.l1;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class d extends l1 {

    /* renamed from: n */
    public final /* synthetic */ i f264315n;

    /* renamed from: o */
    public final /* synthetic */ RecyclerView.LayoutManager f264316o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(i iVar, RecyclerView.LayoutManager layoutManager, Context context) {
        super(context);
        this.f264315n = iVar;
        this.f264316o = layoutManager;
    }

    @Override // androidx.recyclerview.widget.l1, androidx.recyclerview.widget.d3
    public void e(View targetView, e3 state, b3 action) {
        o.g(targetView, "targetView");
        o.g(state, "state");
        o.g(action, "action");
        i iVar = this.f264315n;
        if (iVar.f264323h != null) {
            int[] iArrC = iVar.c(this.f264316o, targetView);
            int i16 = iArrC[0];
            int i17 = iArrC[1];
            int iK = k(Math.max(Math.abs(i16), Math.abs(i17)));
            DecelerateInterpolator decelerateInterpolator = this.f7821i;
            if (iK > 0) {
                action.b(i16, i17, iK, decelerateInterpolator);
            } else {
                action.b(i16, i17, 1, decelerateInterpolator);
            }
        }
    }

    @Override // androidx.recyclerview.widget.l1
    public float j(DisplayMetrics displayMetrics) {
        o.g(displayMetrics, "displayMetrics");
        return this.f264315n.f264324i / displayMetrics.densityDpi;
    }
}
