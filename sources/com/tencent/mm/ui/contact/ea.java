package com.tencent.mm.ui.contact;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class ea implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectContactUI f193760d;

    public ea(SelectContactUI selectContactUI) {
        this.f193760d = selectContactUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/SelectContactUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        SelectContactUI selectContactUI = this.f193760d;
        intent.setClassName(selectContactUI, "com.tencent.mm.ui.contact.GroupCardSelectUI");
        intent.putExtra("group_select_type", true);
        boolean zD = h5.d(selectContactUI.E, 16384);
        intent.putExtra("group_select_need_result", zD);
        if (!zD) {
            SelectContactUI selectContactUI2 = this.f193760d;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(selectContactUI2, arrayList2.toArray(), "com/tencent/mm/ui/contact/SelectContactUI$6", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            selectContactUI2.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(selectContactUI2, "com/tencent/mm/ui/contact/SelectContactUI$6", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else if (selectContactUI.U == 14) {
            intent.putExtra("group_multi_select", true);
            intent.putExtra("already_select_contact", com.tencent.mm.sdk.platformtools.x8.c1(selectContactUI.v7(true), ","));
            intent.putExtra("max_limit_num", selectContactUI.getIntent().getIntExtra("max_limit_num", 9));
            selectContactUI.startActivityForResult(intent, 4);
        } else {
            selectContactUI.startActivityForResult(intent, 0);
        }
        ie0.a.h(this, "com/tencent/mm/ui/contact/SelectContactUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
