package j04;

import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Set;

/* loaded from: classes3.dex */
public final class h extends m2 {

    /* renamed from: d */
    public final int f275429d;

    /* renamed from: e */
    public final int f275430e;

    /* renamed from: f */
    public final Set f275431f;

    public h(int i16, int i17, int i18, boolean z16, Set mIgnoreItemViewTypeSet) {
        kotlin.jvm.internal.o.g(mIgnoreItemViewTypeSet, "mIgnoreItemViewTypeSet");
        this.f275429d = i16;
        this.f275430e = i17;
        this.f275431f = mIgnoreItemViewTypeSet;
        new ColorDrawable(i18);
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        int itemCount;
        int itemViewType;
        SnsMethodCalculate.markStartTimeMs("getItemOffsets", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerGridItemDecoration");
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        if (parent.getAdapter() != null) {
            androidx.recyclerview.widget.c2 adapter = parent.getAdapter();
            kotlin.jvm.internal.o.d(adapter);
            itemCount = adapter.getItemCount();
        } else {
            itemCount = 0;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        int iB = ((RecyclerView.LayoutParams) layoutParams).b();
        if (iB < 0 || itemCount <= 0) {
            SnsMethodCalculate.markEndTimeMs("getItemOffsets", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerGridItemDecoration");
            return;
        }
        if (parent.getAdapter() != null) {
            androidx.recyclerview.widget.c2 adapter2 = parent.getAdapter();
            kotlin.jvm.internal.o.d(adapter2);
            itemViewType = adapter2.getItemViewType(iB);
        } else {
            itemViewType = -1;
        }
        if (itemViewType == -1 || this.f275431f.contains(Integer.valueOf(itemViewType))) {
            outRect.set(0, 0, 0, 0);
            SnsMethodCalculate.markEndTimeMs("getItemOffsets", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerGridItemDecoration");
            return;
        }
        int i16 = this.f275429d;
        int i17 = this.f275430e;
        outRect.set(i16 / 2, i17 / 2, i16 / 2, i17 / 2);
        SnsMethodCalculate.markEndTimeMs("getItemOffsets", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerGridItemDecoration");
    }
}
