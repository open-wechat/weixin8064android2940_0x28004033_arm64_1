package com.tencent.mm.plugin.label.ui.searchContact;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;
import rd5.t0;

/* loaded from: classes.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactManagerUI f134885d;

    public l(ContactManagerUI contactManagerUI) {
        this.f134885d = contactManagerUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/searchContact/ContactManagerUI$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ContactManagerUI contactManagerUI = this.f134885d;
        ContactDataItemList contactDataItemListL6 = contactManagerUI.L6();
        kotlin.jvm.internal.o.d(contactDataItemListL6);
        ArrayList<d> arrayList2 = contactDataItemListL6.B;
        if (arrayList2 != null && arrayList2.size() != 0) {
            i1 i1Var = new i1((Context) contactManagerUI, 1, true);
            i1Var.f198461i = new h(contactManagerUI);
            int i16 = 0;
            String string2 = "";
            for (d dVar : arrayList2) {
                if (TextUtils.isEmpty(dVar.f134864i)) {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(string2);
                    d3 d3Var = dVar.f134865m;
                    sb6.append(d3Var != null ? d3Var.S0() : null);
                    string2 = sb6.toString();
                } else {
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(string2);
                    d3 d3Var2 = dVar.f134865m;
                    sb7.append(d3Var2 != null ? d3Var2.S0() : null);
                    sb7.append('@');
                    sb7.append(dVar.f134864i);
                    string2 = sb7.toString();
                }
                i16++;
                if (i16 < arrayList2.size()) {
                    string2 = string2 + '\u3001';
                }
            }
            if (arrayList2.size() > 1) {
                string = contactManagerUI.getString(R.string.f47003bo2, String.valueOf(arrayList2.size()), string2);
                kotlin.jvm.internal.o.f(string, "getString(...)");
            } else if (arrayList2.size() == 1) {
                string = contactManagerUI.getString(R.string.f47001bo0, string2);
                kotlin.jvm.internal.o.f(string, "getString(...)");
            } else {
                string = "";
            }
            ((t0) t0.f344539d).g(new k(3L, ""));
            i1Var.q(string, 17, is4.a.b(contactManagerUI, 14));
            i1Var.f198469q = new i(contactManagerUI);
            i1Var.u();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/label/ui/searchContact/ContactManagerUI$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
