package com.tencent.mm.plugin.nearlife.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class m implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CheckInLifeUI f143514d;

    public m(CheckInLifeUI checkInLifeUI) {
        this.f143514d = checkInLifeUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/nearlife/ui/CheckInLifeUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CheckInLifeUI.W6(this.f143514d, view, false);
        ie0.a.h(this, "com/tencent/mm/plugin/nearlife/ui/CheckInLifeUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
