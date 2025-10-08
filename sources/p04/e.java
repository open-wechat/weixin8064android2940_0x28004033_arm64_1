package p04;

import android.view.View;
import android.widget.ExpandableListView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI;

/* loaded from: classes10.dex */
public class e implements ExpandableListView.OnGroupClickListener {

    /* renamed from: a */
    public final /* synthetic */ BaseSelectVisibleRangeUI f323568a;

    public e(BaseSelectVisibleRangeUI baseSelectVisibleRangeUI) {
        this.f323568a = baseSelectVisibleRangeUI;
    }

    @Override // android.widget.ExpandableListView.OnGroupClickListener
    public boolean onGroupClick(ExpandableListView expandableListView, View view, int i16, long j16) {
        SnsMethodCalculate.markStartTimeMs("onGroupClick", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI$2");
        boolean zY6 = this.f323568a.Y6(expandableListView, view, i16, j16);
        SnsMethodCalculate.markEndTimeMs("onGroupClick", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI$2");
        return zY6;
    }
}
