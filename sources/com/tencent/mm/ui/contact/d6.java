package com.tencent.mm.ui.contact;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class d6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ModRemarkNameUI f193737d;

    public d6(ModRemarkNameUI modRemarkNameUI, u5 u5Var) {
        this.f193737d = modRemarkNameUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/ModRemarkNameUI$LabelEditOnClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = ModRemarkNameUI.f193541s1;
        ModRemarkNameUI modRemarkNameUI = this.f193737d;
        modRemarkNameUI.getClass();
        Intent intent = new Intent();
        List list = modRemarkNameUI.W;
        if (list != null) {
            intent.putStringArrayListExtra("label_str_list", (ArrayList) list);
        }
        modRemarkNameUI.Y = true;
        intent.putStringArrayListExtra("contact_net_label_list", (ArrayList) modRemarkNameUI.V);
        int i17 = 0;
        String string = "";
        while (true) {
            ArrayList arrayList2 = (ArrayList) list;
            if (i17 >= arrayList2.size()) {
                intent.putExtra("label_id_list", string);
                intent.putExtra("is_stranger", true);
                intent.putExtra("label_username", modRemarkNameUI.f193547i);
                intent.putExtra("contact_search_label_new_list", modRemarkNameUI.f193548l1);
                intent.putExtra("contact_search_label_add_list", modRemarkNameUI.f193554p1);
                intent.putExtra("contact_select_label_add_list", modRemarkNameUI.f193558r1);
                intent.putExtra("contact_select_label_new_list", modRemarkNameUI.f193556q1);
                ((sz2.m) d05.z.f207384a.a(modRemarkNameUI).a(sz2.m.class)).J3(600, intent, false, (ArrayList) list);
                ie0.a.h(this, "com/tencent/mm/ui/contact/ModRemarkNameUI$LabelEditOnClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            String str = (String) arrayList2.get(i17);
            if (!yy0.t1.b(str)) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(string);
                sb6.append(kz2.r.aa().K1(str));
                sb6.append(i17 < arrayList2.size() - 1 ? "," : "");
                string = sb6.toString();
            }
            i17++;
        }
    }
}
