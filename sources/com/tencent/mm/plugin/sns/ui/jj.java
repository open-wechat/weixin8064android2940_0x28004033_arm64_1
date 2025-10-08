package com.tencent.mm.plugin.sns.ui;

import android.os.Process;
import android.widget.AbsListView;
import com.tencent.mm.hardcoder.WXHardCoderJNI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class jj implements AbsListView.OnScrollListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsMsgUI f159592d;

    public jj(SnsMsgUI snsMsgUI) {
        this.f159592d = snsMsgUI;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("onScroll", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$12");
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsMsgUI$12", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsMsgUI$12", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
        SnsMethodCalculate.markEndTimeMs("onScroll", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$12");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        SnsMethodCalculate.markStartTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$12");
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsMsgUI$12", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        int i17 = SnsMsgUI.f157492p0;
        SnsMethodCalculate.markStartTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        SnsMsgUI snsMsgUI = this.f159592d;
        boolean z16 = snsMsgUI.f157508v;
        SnsMethodCalculate.markEndTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        if (!z16) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsMsgUI$12", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
            SnsMethodCalculate.markEndTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$12");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "onListViewScoll %s", Integer.valueOf(i16));
        if (i16 == 2) {
            WXHardCoderJNI wXHardCoderJNI = WXHardCoderJNI.getInstance();
            boolean hcSNSMsgScrollEnable = WXHardCoderJNI.getInstance().getHcSNSMsgScrollEnable();
            SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
            int i18 = snsMsgUI.f157505s;
            SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
            wXHardCoderJNI.stopPerformance(hcSNSMsgScrollEnable, i18);
            int iStartPerformance = WXHardCoderJNI.getInstance().startPerformance(WXHardCoderJNI.getInstance().getHcSNSMsgScrollEnable(), WXHardCoderJNI.getInstance().getHcSNSMsgScrollDelay(), WXHardCoderJNI.getInstance().getHcSNSMsgScrollCPU(), WXHardCoderJNI.getInstance().getHcSNSMsgScrollIO(), WXHardCoderJNI.getInstance().getHcSNSMsgScrollThr() ? Process.myTid() : 0, WXHardCoderJNI.getInstance().getHcSNSMsgScrollTimeout(), 705, WXHardCoderJNI.getInstance().getHcSNSMsgScrollAction(), "MicroMsg.SnsMsgUI");
            SnsMethodCalculate.markStartTimeMs("access$1502", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
            snsMsgUI.f157505s = iStartPerformance;
            SnsMethodCalculate.markEndTimeMs("access$1502", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
            SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
            int i19 = snsMsgUI.f157505s;
            SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "summer hardcoder sns startPerformance [%s]", Integer.valueOf(i19));
        }
        if (absListView.getLastVisiblePosition() != absListView.getCount() - 1) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsMsgUI$12", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
            SnsMethodCalculate.markEndTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$12");
            return;
        }
        if ((!snsMsgUI.D || snsMsgUI.C) && com.tencent.mm.plugin.sns.model.l4.Qb().r1() > 0) {
            if (snsMsgUI.C) {
                com.tencent.mm.plugin.sns.model.l4.Qb().X1();
            }
            snsMsgUI.D = true;
            SnsMsgUI.K6(snsMsgUI).t();
        } else {
            SnsMsgUI.K6(snsMsgUI).t();
        }
        if (i16 == 0) {
            int count = absListView.getCount();
            bk bkVarK6 = SnsMsgUI.K6(snsMsgUI);
            bkVarK6.getClass();
            SnsMethodCalculate.markStartTimeMs("getTotalCount", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
            int i26 = bkVarK6.f158157p;
            SnsMethodCalculate.markEndTimeMs("getTotalCount", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
            if (count < i26) {
                absListView.getCount();
                SnsMsgUI.K6(snsMsgUI).getClass();
                SnsMethodCalculate.markStartTimeMs("getTotalCount", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
                SnsMethodCalculate.markEndTimeMs("getTotalCount", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
                SnsMsgUI.K6(snsMsgUI).onNotifyChange(null, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsMsgUI$12", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
        SnsMethodCalculate.markEndTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$12");
    }
}
