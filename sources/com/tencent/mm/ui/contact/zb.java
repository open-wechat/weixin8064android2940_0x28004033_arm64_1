package com.tencent.mm.ui.contact;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zb implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsTagContactListUI f194337d;

    public zb(SnsTagContactListUI snsTagContactListUI) {
        this.f194337d = snsTagContactListUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/SnsTagContactListUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        Intent intent = new Intent();
        SnsTagContactListUI snsTagContactListUI = this.f194337d;
        com.tencent.mm.contact.l lVar = (com.tencent.mm.contact.l) snsTagContactListUI.f193644f.getItem(i16);
        cw3.j0 j0VarB = cw3.q0.b();
        if (j0VarB == null) {
            snsTagContactListUI.finish();
            ie0.a.h(this, "com/tencent/mm/ui/contact/SnsTagContactListUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        ((com.tencent.mm.plugin.sns.model.d6) j0VarB).h(intent, lVar.h1());
        intent.putExtra("sns_adapter_type", 1);
        oq4.l.j(snsTagContactListUI.getContext(), "sns", ".ui.SnsTimeLineUserPagerUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/ui/contact/SnsTagContactListUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
