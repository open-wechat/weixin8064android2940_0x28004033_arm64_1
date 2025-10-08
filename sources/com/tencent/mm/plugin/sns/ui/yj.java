package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class yj implements com.tencent.mm.ui.q9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsMsgUI f161744a;

    public yj(SnsMsgUI snsMsgUI) {
        this.f161744a = snsMsgUI;
    }

    @Override // com.tencent.mm.ui.q9
    public void a(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onPreReset", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$8");
        SnsMethodCalculate.markEndTimeMs("onPreReset", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$8");
    }

    @Override // com.tencent.mm.ui.q9
    public void b(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onPostReset", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$8");
        SnsMsgUI snsMsgUI = this.f161744a;
        SnsMsgUI.K6(snsMsgUI).getClass();
        SnsMethodCalculate.markStartTimeMs("getTotalCount", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        SnsMethodCalculate.markEndTimeMs("getTotalCount", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        com.tencent.mm.plugin.sns.model.l4.Qb().r1();
        SnsMsgUI.K6(snsMsgUI).y();
        if (snsMsgUI.d7() || SnsMsgUI.K6(snsMsgUI).getCount() != 0) {
            snsMsgUI.f157494e.setVisibility(0);
            SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
            View view = snsMsgUI.f157501o;
            SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsMsgUI$8", "onPostReset", "(Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/SnsMsgUI$8", "onPostReset", "(Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            snsMsgUI.enableOptionMenu(true);
        } else {
            snsMsgUI.f157494e.setVisibility(8);
            SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
            View view2 = snsMsgUI.f157501o;
            SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsMsgUI$8", "onPostReset", "(Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/SnsMsgUI$8", "onPostReset", "(Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            snsMsgUI.enableOptionMenu(snsMsgUI.e7());
        }
        if (!snsMsgUI.d7() && ((SnsMsgUI.K6(snsMsgUI).H() && com.tencent.mm.plugin.sns.model.l4.Qb().r1() == 0) || com.tencent.mm.plugin.sns.model.l4.Qb().r1() == com.tencent.mm.plugin.sns.model.l4.Qb().R0(false))) {
            SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
            View view3 = snsMsgUI.f157496g;
            SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/SnsMsgUI$8", "onPostReset", "(Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/sns/ui/SnsMsgUI$8", "onPostReset", "(Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("onPostReset", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$8");
    }
}
