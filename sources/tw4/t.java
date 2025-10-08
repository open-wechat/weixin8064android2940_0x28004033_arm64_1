package tw4;

import android.database.DataSetObserver;
import com.tencent.mm.ui.base.HorizontalListView;

/* loaded from: classes12.dex */
public class t extends DataSetObserver {

    /* renamed from: a */
    public final /* synthetic */ HorizontalListView f367797a;

    public t(HorizontalListView horizontalListView) {
        this.f367797a = horizontalListView;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        HorizontalListView horizontalListView;
        synchronized (this.f367797a) {
            horizontalListView = this.f367797a;
            horizontalListView.f185671s = true;
        }
        horizontalListView.invalidate();
        this.f367797a.requestLayout();
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        int i16 = HorizontalListView.f185658v;
        HorizontalListView horizontalListView = this.f367797a;
        synchronized (horizontalListView) {
            horizontalListView.c();
            horizontalListView.removeAllViewsInLayout();
            horizontalListView.requestLayout();
        }
        horizontalListView.invalidate();
        horizontalListView.requestLayout();
    }
}
