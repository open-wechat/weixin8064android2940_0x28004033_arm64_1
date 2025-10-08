package p04;

import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI;

/* loaded from: classes7.dex */
public class g implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ BaseSelectVisibleRangeUI f323570d;

    public g(BaseSelectVisibleRangeUI baseSelectVisibleRangeUI) {
        this.f323570d = baseSelectVisibleRangeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI$4");
        this.f323570d.U6();
        SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI$4");
        return true;
    }
}
