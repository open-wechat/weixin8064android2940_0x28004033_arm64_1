package com.tencent.mm.plugin.label.ui.searchContact;

import android.view.View;
import android.widget.CheckBox;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class q implements c75.u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactManagerUI f134890d;

    public q(ContactManagerUI contactManagerUI) {
        this.f134890d = contactManagerUI;
    }

    @Override // c75.u
    public void G(View itemView, c75.c cVar, int i16) {
        ArrayList arrayList;
        ArrayList arrayList2;
        d data = (d) cVar;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(data, "data");
        int i17 = ContactManagerUI.A;
        ContactManagerUI contactManagerUI = this.f134890d;
        contactManagerUI.getClass();
        if (itemView.getTag() instanceof a) {
            Object tag = itemView.getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.label.ui.searchContact.ContactDataItem.ContactViewHolder");
            if (((a) tag).f134851r != null) {
                Object tag2 = itemView.getTag();
                kotlin.jvm.internal.o.e(tag2, "null cannot be cast to non-null type com.tencent.mm.plugin.label.ui.searchContact.ContactDataItem.ContactViewHolder");
                CheckBox checkBox = ((a) tag2).f134851r;
                if (checkBox != null) {
                    checkBox.setChecked(!checkBox.isChecked());
                }
                if (checkBox.isChecked()) {
                    ContactDataItemList contactDataItemListL6 = contactManagerUI.L6();
                    kotlin.jvm.internal.o.d(contactDataItemListL6);
                    List list = contactDataItemListL6.A;
                    d3 d3Var = data.f134865m;
                    list.add(String.valueOf(d3Var != null ? d3Var.h1() : null));
                    ContactDataItemList contactDataItemListL62 = contactManagerUI.L6();
                    if (contactDataItemListL62 != null && (arrayList2 = contactDataItemListL62.B) != null) {
                        arrayList2.add(data);
                    }
                } else {
                    ContactDataItemList contactDataItemListL63 = contactManagerUI.L6();
                    kotlin.jvm.internal.o.d(contactDataItemListL63);
                    List list2 = contactDataItemListL63.A;
                    d3 d3Var2 = data.f134865m;
                    list2.remove(String.valueOf(d3Var2 != null ? d3Var2.h1() : null));
                    ContactDataItemList contactDataItemListL64 = contactManagerUI.L6();
                    if (contactDataItemListL64 != null && (arrayList = contactDataItemListL64.B) != null) {
                        arrayList.remove(data);
                    }
                }
                contactManagerUI.M6();
            }
        }
    }
}
