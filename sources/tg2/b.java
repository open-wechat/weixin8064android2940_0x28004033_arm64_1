package tg2;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.l1;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.AggregationCardLinearLayoutManager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class b extends l1 {

    /* renamed from: n */
    public final /* synthetic */ AggregationCardLinearLayoutManager f364330n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AggregationCardLinearLayoutManager aggregationCardLinearLayoutManager, Context context) {
        super(context);
        this.f364330n = aggregationCardLinearLayoutManager;
    }

    @Override // androidx.recyclerview.widget.l1
    public int i(View view, int i16) {
        int i17 = super.i(view, i16);
        m2.j(this.f364330n.f114642v, "[calculateDyToMakeVisible] dy = " + i17, null);
        return i17;
    }

    @Override // androidx.recyclerview.widget.l1
    public float j(DisplayMetrics displayMetrics) {
        kotlin.jvm.internal.o.g(displayMetrics, "displayMetrics");
        return 100.0f / displayMetrics.densityDpi;
    }
}
