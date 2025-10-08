package q55;

import android.database.DataSetObserver;
import com.tencent.mm.ui.widget.sortlist.DragSortListView;

/* loaded from: classes10.dex */
public class g extends DataSetObserver {

    /* renamed from: a */
    public final /* synthetic */ h f333390a;

    public g(h hVar, DragSortListView dragSortListView) {
        this.f333390a = hVar;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        this.f333390a.notifyDataSetChanged();
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        this.f333390a.notifyDataSetInvalidated();
    }
}
