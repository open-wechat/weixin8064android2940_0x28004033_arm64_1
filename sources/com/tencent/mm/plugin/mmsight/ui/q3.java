package com.tencent.mm.plugin.mmsight.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class q3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ t3 f140611d;

    public q3(r3 r3Var, t3 t3Var) {
        this.f140611d = t3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mmsight/ui/SightSettingsUI$ChoiceAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t3 t3Var = this.f140611d;
        t3Var.getClass();
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        int i16 = 0;
        while (true) {
            String[] strArr = t3Var.f140628b;
            if (i16 >= strArr.length) {
                tw4.e1.c(t3Var.f140631e, "", linkedList, linkedList2, "", new s3(t3Var));
                ie0.a.h(this, "com/tencent/mm/plugin/mmsight/ui/SightSettingsUI$ChoiceAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            } else {
                linkedList.add(strArr[i16]);
                linkedList2.add(Integer.valueOf(i16));
                i16++;
            }
        }
    }
}
