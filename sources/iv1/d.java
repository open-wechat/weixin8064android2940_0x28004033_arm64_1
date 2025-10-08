package iv1;

import android.content.Context;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b3;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.l1;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class d extends l1 {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ e f272639n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, Context context) {
        super(context);
        this.f272639n = eVar;
    }

    @Override // androidx.recyclerview.widget.l1, androidx.recyclerview.widget.d3
    public void e(View targetView, e3 state, b3 action) {
        o.g(targetView, "targetView");
        o.g(state, "state");
        o.g(action, "action");
        e eVar = this.f272639n;
        RecyclerView recyclerView = eVar.f272640f;
        if (recyclerView != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
            o.d(layoutManager);
            int[] iArrC = eVar.c(layoutManager, targetView);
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
}
