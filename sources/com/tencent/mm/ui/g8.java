package com.tencent.mm.ui;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.DoubleClickWechatReportStruct;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class g8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LauncherUIBottomTabView f195526d;

    public g8(LauncherUIBottomTabView launcherUIBottomTabView) {
        this.f195526d = launcherUIBottomTabView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.tencent.mm.sdk.platformtools.q3 q3Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/LauncherUIBottomTabView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int iIntValue = ((Integer) view.getTag()).intValue();
        LauncherUIBottomTabView launcherUIBottomTabView = this.f195526d;
        int i16 = launcherUIBottomTabView.f185268y;
        com.tencent.mm.sdk.platformtools.q3 q3Var2 = launcherUIBottomTabView.C;
        if (i16 == iIntValue && iIntValue == 0 && System.currentTimeMillis() - launcherUIBottomTabView.f185267x <= 300) {
            q3Var2.removeMessages(0);
            ((tq.a) com.tencent.mm.sdk.event.q.f181913a.a(tq.a.class)).B3(Integer.valueOf(launcherUIBottomTabView.E));
            launcherUIBottomTabView.f185267x = System.currentTimeMillis();
            launcherUIBottomTabView.f185268y = iIntValue;
            ie0.a.h(this, "com/tencent/mm/ui/LauncherUIBottomTabView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        String str = "(Landroid/view/View;)V";
        if (iIntValue == 0) {
            long j16 = launcherUIBottomTabView.E;
            DoubleClickWechatReportStruct doubleClickWechatReportStruct = new DoubleClickWechatReportStruct();
            q3Var = q3Var2;
            doubleClickWechatReportStruct.f53137d = 1L;
            doubleClickWechatReportStruct.f53138e = j16;
            doubleClickWechatReportStruct.f53139f = 0L;
            doubleClickWechatReportStruct.f53140g = doubleClickWechatReportStruct.b("UserName", "", true);
            doubleClickWechatReportStruct.k();
        } else {
            q3Var = q3Var2;
        }
        if (launcherUIBottomTabView.f185251e != null) {
            if (iIntValue != 0 || launcherUIBottomTabView.f185268y != 0) {
                launcherUIBottomTabView.f185267x = System.currentTimeMillis();
                launcherUIBottomTabView.f185268y = iIntValue;
                launcherUIBottomTabView.f185251e.onTabClick(iIntValue);
                ie0.a.h(this, "com/tencent/mm/ui/LauncherUIBottomTabView$1", "android/view/View$OnClickListener", "onClick", str);
                return;
            }
            q3Var.sendEmptyMessageDelayed(0, 300L);
        }
        launcherUIBottomTabView.f185267x = System.currentTimeMillis();
        launcherUIBottomTabView.f185268y = iIntValue;
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LauncherUITabView", "on tab click, index %d, but listener is null", (Integer) view.getTag());
        ie0.a.h(this, "com/tencent/mm/ui/LauncherUIBottomTabView$1", "android/view/View$OnClickListener", "onClick", str);
    }
}
