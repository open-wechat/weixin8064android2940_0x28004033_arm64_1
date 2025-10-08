package p04;

import android.view.View;
import android.widget.ExpandableListView;
import com.tencent.mm.autogen.mmdata.rpt.TimelineGroupUserBehaviorStruct;
import com.tencent.mm.plugin.sns.statistics.l0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI;
import com.tencent.mm.plugin.sns.ui.xi;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import rg0.j1;

/* loaded from: classes10.dex */
public class f implements ExpandableListView.OnChildClickListener {

    /* renamed from: a */
    public final /* synthetic */ BaseSelectVisibleRangeUI f323569a;

    public f(BaseSelectVisibleRangeUI baseSelectVisibleRangeUI) {
        this.f323569a = baseSelectVisibleRangeUI;
    }

    @Override // android.widget.ExpandableListView.OnChildClickListener
    public boolean onChildClick(ExpandableListView expandableListView, View view, int i16, int i17, long j16) {
        int i18;
        SnsMethodCalculate.markStartTimeMs("onChildClick", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI$3");
        BaseSelectVisibleRangeUI baseSelectVisibleRangeUI = this.f323569a;
        int iN = baseSelectVisibleRangeUI.f160819s.n(i16);
        m2.j("MicroMsg.BaseSelectVisibleRangeUI", "ExpandableListView click groupPosition:%d, childPosition:%d, visibleState:%d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(iN));
        if (baseSelectVisibleRangeUI.f160819s.a(iN, i17, xi.f161649x)) {
            SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
            baseSelectVisibleRangeUI.f160823w = iN;
            SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
            baseSelectVisibleRangeUI.W6();
            l0 l0Var = l0.f155111l0;
            l0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("increaseFromContactClick", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            TimelineGroupUserBehaviorStruct timelineGroupUserBehaviorStruct = l0Var.f155135m;
            if (timelineGroupUserBehaviorStruct != null) {
                int i19 = timelineGroupUserBehaviorStruct.f58329s;
                if (i19 <= 0) {
                    timelineGroupUserBehaviorStruct.f58329s = 1;
                } else {
                    timelineGroupUserBehaviorStruct.f58329s = i19 + 1;
                }
            }
            SnsMethodCalculate.markEndTimeMs("increaseFromContactClick", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        } else if (baseSelectVisibleRangeUI.f160819s.a(iN, i17, xi.f161648w)) {
            SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
            baseSelectVisibleRangeUI.f160823w = iN;
            SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
            baseSelectVisibleRangeUI.X6();
            l0 l0Var2 = l0.f155111l0;
            l0Var2.getClass();
            SnsMethodCalculate.markStartTimeMs("increaseFromChatroomClick", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            TimelineGroupUserBehaviorStruct timelineGroupUserBehaviorStruct2 = l0Var2.f155135m;
            if (timelineGroupUserBehaviorStruct2 != null) {
                int i26 = timelineGroupUserBehaviorStruct2.f58325o;
                if (i26 <= 0) {
                    timelineGroupUserBehaviorStruct2.f58325o = 1;
                } else {
                    timelineGroupUserBehaviorStruct2.f58325o = i26 + 1;
                }
            }
            SnsMethodCalculate.markEndTimeMs("increaseFromChatroomClick", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        } else if (baseSelectVisibleRangeUI.f160816p && baseSelectVisibleRangeUI.f160819s.a(iN, i17, xi.f161650y)) {
            xi xiVar = baseSelectVisibleRangeUI.f160818r;
            boolean z16 = !xiVar.f161653e;
            xiVar.f161653e = z16;
            if (z16) {
                xiVar.d();
                baseSelectVisibleRangeUI.f160818r.f161663o.clear();
            }
            baseSelectVisibleRangeUI.enableOptionMenu(baseSelectVisibleRangeUI.Z6());
            baseSelectVisibleRangeUI.f160818r.notifyDataSetChanged();
        } else {
            xi xiVar2 = baseSelectVisibleRangeUI.f160818r;
            SnsMethodCalculate.markStartTimeMs("getChildExtraIndexCount", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
            if (baseSelectVisibleRangeUI.f160816p) {
                i18 = xi.f161650y + 1;
                SnsMethodCalculate.markEndTimeMs("getChildExtraIndexCount", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
            } else {
                i18 = xi.f161649x + 1;
                SnsMethodCalculate.markEndTimeMs("getChildExtraIndexCount", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
            }
            String str = (String) xiVar2.getChild(i16, i17 - i18);
            xi xiVar3 = baseSelectVisibleRangeUI.f160818r;
            xiVar3.getClass();
            SnsMethodCalculate.markStartTimeMs("addNewTopFive", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
            if (xiVar3.g() != null) {
                ArrayList arrayList = new ArrayList(xiVar3.g());
                if (!xiVar3.i(arrayList, str)) {
                    if (arrayList.size() == 5) {
                        arrayList.remove(4);
                        arrayList.add(0, str);
                    } else {
                        arrayList.add(0, str);
                    }
                    String strC1 = x8.c1(arrayList, ",");
                    j1.i();
                    j1.u().d().w(335875, strC1);
                }
            } else {
                j1.i();
                j1.u().d().w(335875, str);
            }
            SnsMethodCalculate.markEndTimeMs("addNewTopFive", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
            if (baseSelectVisibleRangeUI.f160819s.b(i16, 2)) {
                BaseSelectVisibleRangeUI.M6(baseSelectVisibleRangeUI, 1, baseSelectVisibleRangeUI.f160818r.f161662n, str, view);
            } else if (baseSelectVisibleRangeUI.f160819s.b(i16, 3)) {
                BaseSelectVisibleRangeUI.M6(baseSelectVisibleRangeUI, 2, baseSelectVisibleRangeUI.f160818r.f161663o, str, view);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onChildClick", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI$3");
        return true;
    }
}
