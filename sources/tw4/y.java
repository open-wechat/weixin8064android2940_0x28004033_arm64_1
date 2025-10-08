package tw4;

import android.database.DataSetObserver;
import com.tencent.mm.ui.base.HorizontalListViewV2;

/* loaded from: classes12.dex */
public class y extends DataSetObserver {

    /* renamed from: a */
    public final /* synthetic */ HorizontalListViewV2 f367873a;

    public y(HorizontalListViewV2 horizontalListViewV2) {
        this.f367873a = horizontalListViewV2;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        HorizontalListViewV2 horizontalListViewV2 = this.f367873a;
        horizontalListViewV2.f185679i = true;
        horizontalListViewV2.k();
        horizontalListViewV2.invalidate();
        horizontalListViewV2.requestLayout();
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        HorizontalListViewV2 horizontalListViewV2 = this.f367873a;
        horizontalListViewV2.getClass();
        horizontalListViewV2.k();
        horizontalListViewV2.f();
        horizontalListViewV2.removeAllViewsInLayout();
        horizontalListViewV2.requestLayout();
        horizontalListViewV2.invalidate();
        horizontalListViewV2.requestLayout();
    }
}
