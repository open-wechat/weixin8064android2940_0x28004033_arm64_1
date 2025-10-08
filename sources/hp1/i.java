package hp1;

import android.view.View;
import com.tencent.mm.plugin.collect.ui.CollectBillListUI;

/* loaded from: classes10.dex */
public class i implements tw4.k5 {

    /* renamed from: d */
    public final /* synthetic */ CollectBillListUI f263953d;

    public i(CollectBillListUI collectBillListUI) {
        this.f263953d = collectBillListUI;
    }

    @Override // tw4.k5
    public boolean E0() {
        View childAt;
        CollectBillListUI collectBillListUI = this.f263953d;
        int firstVisiblePosition = collectBillListUI.f90926e.getFirstVisiblePosition();
        return firstVisiblePosition == 0 && (childAt = collectBillListUI.f90926e.getChildAt(firstVisiblePosition)) != null && childAt.getX() == 0.0f;
    }
}
