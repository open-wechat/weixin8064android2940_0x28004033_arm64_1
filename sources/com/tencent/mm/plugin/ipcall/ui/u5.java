package com.tencent.mm.plugin.ipcall.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class u5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ IPCallUserProfileUI f134551d;

    public u5(IPCallUserProfileUI iPCallUserProfileUI) {
        this.f134551d = iPCallUserProfileUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallUserProfileUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12766, 3);
        s5 s5Var = new s5(this);
        IPCallUserProfileUI iPCallUserProfileUI = this.f134551d;
        xp4.a aVar = new xp4.a(iPCallUserProfileUI, s5Var);
        LinkedList linkedList = new LinkedList();
        linkedList.add(86);
        aVar.f425863e = new t5(this);
        aVar.b(iPCallUserProfileUI.f134259t, linkedList, true, "");
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallUserProfileUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
