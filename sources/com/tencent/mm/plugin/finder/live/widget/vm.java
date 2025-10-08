package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import wq4.th1;

/* loaded from: classes3.dex */
public final class vm implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zm f113456d;

    public vm(zm zmVar) {
        this.f113456d = zmVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FinderContact finderContact;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveMemebrProfileWidget$updateButtonByTag$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        zm zmVar = this.f113456d;
        zmVar.Z();
        di5.l lVar = zmVar.N;
        if (lVar != null) {
            th1 th1Var = zmVar.P;
            lVar.invoke((th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact.getUsername());
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveMemebrProfileWidget$updateButtonByTag$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
