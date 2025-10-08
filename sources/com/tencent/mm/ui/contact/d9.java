package com.tencent.mm.ui.contact;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class d9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectContactUI f193739d;

    public d9(SelectContactUI selectContactUI) {
        this.f193739d = selectContactUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/SelectContactUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (!com.tencent.mm.sdk.platformtools.i9.ContactOa.k(view.getContext(), null)) {
            ie0.a.h(this, "com/tencent/mm/ui/contact/SelectContactUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("list_attr", 16384);
        oq4.l.n(this.f193739d, "brandservice", ".ui.BrandServiceIndexUI", intent, 2);
        ie0.a.h(this, "com/tencent/mm/ui/contact/SelectContactUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
