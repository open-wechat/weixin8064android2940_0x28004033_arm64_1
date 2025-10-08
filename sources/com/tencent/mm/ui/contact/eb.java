package com.tencent.mm.ui.contact;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class eb implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsLabelContactListUI f193761d;

    public eb(SnsLabelContactListUI snsLabelContactListUI) {
        this.f193761d = snsLabelContactListUI;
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
        ie0.a.b("com/tencent/mm/ui/contact/SnsLabelContactListUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        Intent intent = new Intent();
        SnsLabelContactListUI snsLabelContactListUI = this.f193761d;
        com.tencent.mm.contact.l lVar = (com.tencent.mm.contact.l) snsLabelContactListUI.f193635f.getItem(i16);
        cw3.j0 j0VarB = cw3.q0.b();
        if (j0VarB == null) {
            snsLabelContactListUI.finish();
            ie0.a.h(this, "com/tencent/mm/ui/contact/SnsLabelContactListUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        ((com.tencent.mm.plugin.sns.model.d6) j0VarB).h(intent, lVar.h1());
        intent.putExtra("Contact_User", lVar.h1());
        ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.i(intent, snsLabelContactListUI);
        ie0.a.h(this, "com/tencent/mm/ui/contact/SnsLabelContactListUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
