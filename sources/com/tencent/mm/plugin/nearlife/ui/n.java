package com.tencent.mm.plugin.nearlife.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CheckInLifeUI f143515d;

    public n(CheckInLifeUI checkInLifeUI) {
        this.f143515d = checkInLifeUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/nearlife/ui/CheckInLifeUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CheckInLifeUI.W6(this.f143515d, view, true);
        ie0.a.h(this, "com/tencent/mm/plugin/nearlife/ui/CheckInLifeUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
