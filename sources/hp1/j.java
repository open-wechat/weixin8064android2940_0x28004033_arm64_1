package hp1;

import android.view.View;
import android.widget.ListView;
import com.tencent.mm.plugin.collect.ui.CollectBillListUI;

/* loaded from: classes10.dex */
public class j implements tw4.j5 {

    /* renamed from: d */
    public final /* synthetic */ CollectBillListUI f263970d;

    public j(CollectBillListUI collectBillListUI) {
        this.f263970d = collectBillListUI;
    }

    @Override // tw4.j5
    public boolean x5() {
        CollectBillListUI collectBillListUI = this.f263970d;
        if (collectBillListUI.f90929h.getVisibility() == 0) {
            return true;
        }
        ListView listView = collectBillListUI.f90926e;
        View childAt = listView.getChildAt(listView.getChildCount() - 1);
        return childAt != null && childAt.getBottom() <= collectBillListUI.f90926e.getHeight() && collectBillListUI.f90926e.getLastVisiblePosition() == collectBillListUI.f90926e.getAdapter().getCount() - 1;
    }
}
