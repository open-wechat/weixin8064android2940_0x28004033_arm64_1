package androidx.recyclerview.widget;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* loaded from: classes13.dex */
public class u1 extends l1 {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ v1 f7921n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(v1 v1Var, Context context) {
        super(context);
        this.f7921n = v1Var;
    }

    @Override // androidx.recyclerview.widget.l1, androidx.recyclerview.widget.d3
    public void e(View view, e3 e3Var, b3 b3Var) {
        v1 v1Var = this.f7921n;
        int[] iArrC = v1Var.c(v1Var.f7863a.getLayoutManager(), view);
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

    @Override // androidx.recyclerview.widget.l1
    public int l(int i16) {
        return Math.min(100, super.l(i16));
    }
}
