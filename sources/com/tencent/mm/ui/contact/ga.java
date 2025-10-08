package com.tencent.mm.ui.contact;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class ga implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectContactUI f193803d;

    public ga(SelectContactUI selectContactUI) {
        this.f193803d = selectContactUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/SelectContactUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("privacy_from_select_contact_ui", true);
        intent.putExtra("option_button_wording_res_id", R.string.f46430vn);
        SelectContactUI selectContactUI = this.f193803d;
        intent.setClassName(selectContactUI, "com.tencent.mm.plugin.label.ui.ContactLabelSelectUI");
        selectContactUI.startActivityForResult(intent, 7);
        selectContactUI.X1 = System.currentTimeMillis();
        ie0.a.h(this, "com/tencent/mm/ui/contact/SelectContactUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
