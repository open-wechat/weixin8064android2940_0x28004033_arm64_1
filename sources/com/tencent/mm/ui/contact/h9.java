package com.tencent.mm.ui.contact;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class h9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectContactUI f193853d;

    public h9(SelectContactUI selectContactUI) {
        this.f193853d = selectContactUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/SelectContactUI$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (!com.tencent.mm.sdk.platformtools.i9.ContactWeCom.k(view.getContext(), null)) {
            ie0.a.h(this, "com/tencent/mm/ui/contact/SelectContactUI$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        SelectContactUI selectContactUI = this.f193853d;
        Intent intent = new Intent(selectContactUI.getIntent());
        intent.setClass(selectContactUI.getContext(), OpenIMSelectContactUI.class);
        intent.removeExtra("titile");
        intent.putExtra("openim_appid", "3552365301");
        ArrayList arrayList2 = new ArrayList();
        for (String str : selectContactUI.S) {
            if (com.tencent.mm.storage.d3.d4(str)) {
                arrayList2.add(str);
            }
        }
        intent.putExtra("already_select_contact", com.tencent.mm.sdk.platformtools.x8.c1(arrayList2, ","));
        selectContactUI.startActivityForResult(intent, 5);
        ie0.a.h(this, "com/tencent/mm/ui/contact/SelectContactUI$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
