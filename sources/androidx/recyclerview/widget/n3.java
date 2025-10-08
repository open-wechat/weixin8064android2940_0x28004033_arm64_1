package androidx.recyclerview.widget;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* loaded from: classes13.dex */
public class n3 extends l1 {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ o3 f7858n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(o3 o3Var, Context context) {
        super(context);
        this.f7858n = o3Var;
    }

    @Override // androidx.recyclerview.widget.l1, androidx.recyclerview.widget.d3
    public void e(View view, e3 e3Var, b3 b3Var) {
        o3 o3Var = this.f7858n;
        RecyclerView recyclerView = o3Var.f7863a;
        if (recyclerView == null) {
            return;
        }
        int[] iArrC = o3Var.c(recyclerView.getLayoutManager(), view);
        int i16 = iArrC[0];
        int i17 = iArrC[1];
        int iK = k(Math.max(Math.abs(i16), Math.abs(i17)));
        if (iK > 0) {
            b3Var.b(i16, i17, iK, this.f7821i);
        }
    }

    @Override // androidx.recyclerview.widget.l1
    public float j(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
