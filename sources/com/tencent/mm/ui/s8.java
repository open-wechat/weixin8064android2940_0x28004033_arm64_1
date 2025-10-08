package com.tencent.mm.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class s8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LauncherUITabView f196587d;

    public s8(LauncherUITabView launcherUITabView) {
        this.f196587d = launcherUITabView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/LauncherUITabView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int iIntValue = ((Integer) view.getTag()).intValue();
        LauncherUITabView launcherUITabView = this.f196587d;
        if (launcherUITabView.f185282r == iIntValue && iIntValue == 0 && System.currentTimeMillis() - launcherUITabView.f185281q <= 300) {
            launcherUITabView.f185284t.removeMessages(0);
            ((tq.a) com.tencent.mm.sdk.event.q.f181913a.a(tq.a.class)).B3(0);
            launcherUITabView.f185281q = System.currentTimeMillis();
            launcherUITabView.f185282r = iIntValue;
            ie0.a.h(this, "com/tencent/mm/ui/LauncherUITabView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (launcherUITabView.f185276i != null) {
            if (iIntValue != 0 || launcherUITabView.f185282r != 0) {
                launcherUITabView.f185281q = System.currentTimeMillis();
                launcherUITabView.f185282r = iIntValue;
                launcherUITabView.f185276i.onTabClick(iIntValue);
                ie0.a.h(this, "com/tencent/mm/ui/LauncherUITabView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            launcherUITabView.f185284t.sendEmptyMessageDelayed(0, 300L);
        }
        launcherUITabView.f185281q = System.currentTimeMillis();
        launcherUITabView.f185282r = iIntValue;
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LauncherUITabView", "on tab click, index %d, but listener is null", (Integer) view.getTag());
        ie0.a.h(this, "com/tencent/mm/ui/LauncherUITabView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
