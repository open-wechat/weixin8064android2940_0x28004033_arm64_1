package com.tencent.mm.ui.contact;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class x6 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OnlyChatContactMgrUI f194298d;

    public x6(OnlyChatContactMgrUI onlyChatContactMgrUI) {
        this.f194298d = onlyChatContactMgrUI;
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
        ie0.a.b("com/tencent/mm/ui/contact/OnlyChatContactMgrUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        OnlyChatContactMgrUI onlyChatContactMgrUI = this.f194298d;
        com.tencent.mm.ui.contact.item.d item = onlyChatContactMgrUI.f193578f.getItem(i16);
        if (item == null || !(item instanceof com.tencent.mm.ui.contact.item.u)) {
            ie0.a.h(this, "com/tencent/mm/ui/contact/OnlyChatContactMgrUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        String str = ((com.tencent.mm.ui.contact.item.u) item).f193896y;
        i7 i7Var = onlyChatContactMgrUI.f193578f;
        if (i7Var.f194114f) {
            LinkedList linkedList = (LinkedList) i7Var.f193886r;
            if (linkedList.contains(str)) {
                linkedList.remove(str);
            } else {
                linkedList.add(str);
            }
            i7Var.notifyDataSetChanged();
            if (((LinkedList) onlyChatContactMgrUI.f193578f.f193886r).size() > 0) {
                onlyChatContactMgrUI.f193584o.setText(onlyChatContactMgrUI.getString(R.string.f45854ec) + "(" + ((LinkedList) onlyChatContactMgrUI.f193578f.f193886r).size() + ")");
                onlyChatContactMgrUI.f193584o.setEnabled(true);
            } else {
                onlyChatContactMgrUI.f193584o.setText(onlyChatContactMgrUI.getString(R.string.f45854ec));
                onlyChatContactMgrUI.f193584o.setEnabled(false);
            }
        } else {
            if (com.tencent.mm.storage.d3.b4(str)) {
                Intent intent = new Intent(onlyChatContactMgrUI.getContext(), (Class<?>) AddressUI.class);
                intent.putExtra("Contact_GroupFilter_Type", "@biz.contact");
                OnlyChatContactMgrUI onlyChatContactMgrUI2 = this.f194298d;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent);
                Collections.reverse(arrayList2);
                ie0.a.d(onlyChatContactMgrUI2, arrayList2.toArray(), "com/tencent/mm/ui/contact/OnlyChatContactMgrUI$2", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                onlyChatContactMgrUI2.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(onlyChatContactMgrUI2, "com/tencent/mm/ui/contact/OnlyChatContactMgrUI$2", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                ie0.a.h(this, "com/tencent/mm/ui/contact/OnlyChatContactMgrUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                return;
            }
            Intent intent2 = new Intent();
            intent2.putExtra("Contact_User", str);
            intent2.putExtra("Contact_Scene", 3);
            intent2.putExtra("CONTACT_INFO_UI_SOURCE", 4);
            if (str != null && str.length() > 0) {
                oq4.l.j(onlyChatContactMgrUI.getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent2, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/contact/OnlyChatContactMgrUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
