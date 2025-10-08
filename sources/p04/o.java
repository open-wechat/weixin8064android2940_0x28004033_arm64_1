package p04;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.List;
import ph5.c0;
import ph5.n0;

/* loaded from: classes7.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f323579a = oh5.h.a(new n(this));

    public final boolean a(int i16, int i17, int i18) {
        q qVar;
        SnsMethodCalculate.markStartTimeMs("checkMatchChildKeyByChildPos", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        SnsMethodCalculate.markStartTimeMs("getChildKeyByChildPosition", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        SnsMethodCalculate.markStartTimeMs("findSelectVisibleChildItemByChildPosition", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        r rVarH = h(i16);
        Integer numValueOf = null;
        if (rVarH == null) {
            SnsMethodCalculate.markEndTimeMs("findSelectVisibleChildItemByChildPosition", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
            qVar = null;
        } else {
            SnsMethodCalculate.markStartTimeMs("getChildItems", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupHeaderConfigItem");
            SnsMethodCalculate.markEndTimeMs("getChildItems", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupHeaderConfigItem");
            qVar = (q) n0.Y(rVarH.f323587d, i17);
            SnsMethodCalculate.markEndTimeMs("findSelectVisibleChildItemByChildPosition", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        }
        if (qVar != null) {
            SnsMethodCalculate.markStartTimeMs("getChildKey", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupChildConfigItem");
            SnsMethodCalculate.markEndTimeMs("getChildKey", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupChildConfigItem");
            numValueOf = Integer.valueOf(qVar.f323581b);
        }
        SnsMethodCalculate.markEndTimeMs("getChildKeyByChildPosition", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        boolean z16 = numValueOf != null && i18 == numValueOf.intValue();
        SnsMethodCalculate.markEndTimeMs("checkMatchChildKeyByChildPos", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        return z16;
    }

    public final boolean b(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("checkMatchTargetVisibilityByPos", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        boolean z16 = n(i16) == i17;
        SnsMethodCalculate.markEndTimeMs("checkMatchTargetVisibilityByPos", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        return z16;
    }

    public abstract List c();

    public final int d(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("findChildSubTitleResId", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        q qVarG = g(i16, i17);
        if (qVarG == null) {
            SnsMethodCalculate.markEndTimeMs("findChildSubTitleResId", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
            return 0;
        }
        SnsMethodCalculate.markStartTimeMs("getSubTitleResId", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupChildConfigItem");
        SnsMethodCalculate.markEndTimeMs("getSubTitleResId", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupChildConfigItem");
        SnsMethodCalculate.markEndTimeMs("findChildSubTitleResId", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        return qVarG.f323583d;
    }

    public final int e(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("findChildTitleResId", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        q qVarG = g(i16, i17);
        if (qVarG == null) {
            SnsMethodCalculate.markEndTimeMs("findChildTitleResId", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
            return 0;
        }
        SnsMethodCalculate.markStartTimeMs("getTitleResId", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupChildConfigItem");
        SnsMethodCalculate.markEndTimeMs("getTitleResId", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupChildConfigItem");
        SnsMethodCalculate.markEndTimeMs("findChildTitleResId", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        return qVarG.f323582c;
    }

    public int f(int i16) {
        SnsMethodCalculate.markStartTimeMs("findHeaderTitleTextColor", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        int iD = is4.a.d(a3.f181960a, R.color.a0c);
        SnsMethodCalculate.markEndTimeMs("findHeaderTitleTextColor", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        return iD;
    }

    public final q g(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("findSelectVisibleChildItemByChildKey", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        r rVarH = h(i16);
        if (rVarH == null) {
            SnsMethodCalculate.markEndTimeMs("findSelectVisibleChildItemByChildKey", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
            return null;
        }
        SnsMethodCalculate.markStartTimeMs("getChildItems", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupHeaderConfigItem");
        SnsMethodCalculate.markEndTimeMs("getChildItems", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupHeaderConfigItem");
        for (q qVar : rVarH.f323587d) {
            qVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getChildKey", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupChildConfigItem");
            SnsMethodCalculate.markEndTimeMs("getChildKey", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupChildConfigItem");
            if (qVar.f323581b == i17) {
                SnsMethodCalculate.markEndTimeMs("findSelectVisibleChildItemByChildKey", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
                return qVar;
            }
        }
        SnsMethodCalculate.markEndTimeMs("findSelectVisibleChildItemByChildKey", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        return null;
    }

    public final r h(int i16) {
        SnsMethodCalculate.markStartTimeMs("findSelectVisibleGroupHeaderItem", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        for (r rVar : l()) {
            rVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getVisibleState", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupHeaderConfigItem");
            SnsMethodCalculate.markEndTimeMs("getVisibleState", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupHeaderConfigItem");
            if (rVar.f323584a == i16) {
                SnsMethodCalculate.markEndTimeMs("findSelectVisibleGroupHeaderItem", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
                return rVar;
            }
        }
        SnsMethodCalculate.markEndTimeMs("findSelectVisibleGroupHeaderItem", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        return null;
    }

    public final int i(int i16) {
        SnsMethodCalculate.markStartTimeMs("getGroupPositionByVisibleState", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        int i17 = 0;
        for (Object obj : l()) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                c0.p();
                throw null;
            }
            r rVar = (r) obj;
            rVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getVisibleState", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupHeaderConfigItem");
            SnsMethodCalculate.markEndTimeMs("getVisibleState", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupHeaderConfigItem");
            if (rVar.f323584a == i16) {
                SnsMethodCalculate.markEndTimeMs("getGroupPositionByVisibleState", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
                return i17;
            }
            i17 = i18;
        }
        SnsMethodCalculate.markEndTimeMs("getGroupPositionByVisibleState", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        return 0;
    }

    public int j(int i16) {
        SnsMethodCalculate.markStartTimeMs("getHeaderCheckBoxVisibility", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        SnsMethodCalculate.markEndTimeMs("getHeaderCheckBoxVisibility", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        return 0;
    }

    public int k(int i16) {
        SnsMethodCalculate.markStartTimeMs("getHeaderPaddingLeft", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        int iH = is4.a.h(a3.f181960a, R.dimen.f36506cn);
        SnsMethodCalculate.markEndTimeMs("getHeaderPaddingLeft", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        return iH;
    }

    public final List l() {
        SnsMethodCalculate.markStartTimeMs("getSelectVisibleGroupHeaders", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        List list = (List) ((oh5.n) this.f323579a).getValue();
        SnsMethodCalculate.markEndTimeMs("getSelectVisibleGroupHeaders", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        return list;
    }

    public int m(int i16) {
        SnsMethodCalculate.markStartTimeMs("getSubHeaderTitleVisibility", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        SnsMethodCalculate.markEndTimeMs("getSubHeaderTitleVisibility", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        return 0;
    }

    public final int n(int i16) {
        int i17;
        SnsMethodCalculate.markStartTimeMs("getVisibleStateByPos", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        r rVar = (r) n0.Y(l(), i16);
        if (rVar != null) {
            SnsMethodCalculate.markStartTimeMs("getVisibleState", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupHeaderConfigItem");
            SnsMethodCalculate.markEndTimeMs("getVisibleState", "com.tencent.mm.plugin.sns.ui.visiblerange.SelectVisibleGroupHeaderConfigItem");
            i17 = rVar.f323584a;
        } else {
            i17 = 0;
        }
        SnsMethodCalculate.markEndTimeMs("getVisibleStateByPos", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        return i17;
    }

    public final boolean o(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("matchTargetVisibilityState", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        boolean z16 = i16 == i17;
        SnsMethodCalculate.markEndTimeMs("matchTargetVisibilityState", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        return z16;
    }

    public boolean p(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("preCheckOnSelectVisibleState", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        SnsMethodCalculate.markEndTimeMs("preCheckOnSelectVisibleState", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        return true;
    }
}
