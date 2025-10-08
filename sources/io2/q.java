package io2;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.l1;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;

/* loaded from: classes10.dex */
public final class q extends l1 {

    /* renamed from: n */
    public final /* synthetic */ FinderLinearLayoutManager f271738n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(FinderLinearLayoutManager finderLinearLayoutManager, Context context) {
        super(context);
        this.f271738n = finderLinearLayoutManager;
    }

    @Override // androidx.recyclerview.widget.l1
    public float j(DisplayMetrics displayMetrics) {
        int i16;
        kotlin.jvm.internal.o.g(displayMetrics, "displayMetrics");
        FinderLinearLayoutManager finderLinearLayoutManager = this.f271738n;
        finderLinearLayoutManager.getClass();
        float f16 = finderLinearLayoutManager.f124615y;
        if (f16 > 0.0f) {
            i16 = displayMetrics.heightPixels;
        } else {
            f16 = finderLinearLayoutManager.f124614x;
            i16 = displayMetrics.densityDpi;
        }
        return f16 / i16;
    }
}
