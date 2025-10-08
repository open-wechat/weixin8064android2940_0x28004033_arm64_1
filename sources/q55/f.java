package q55;

import android.database.DataSetObserver;
import com.tencent.mm.ui.widget.sortlist.DragSortListView;

/* loaded from: classes12.dex */
public class f extends DataSetObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DragSortListView f333389a;

    public f(DragSortListView dragSortListView) {
        this.f333389a = dragSortListView;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        DragSortListView dragSortListView = this.f333389a;
        if (dragSortListView.f199110z == 4) {
            dragSortListView.g();
        }
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        DragSortListView dragSortListView = this.f333389a;
        if (dragSortListView.f199110z == 4) {
            dragSortListView.g();
        }
    }
}
