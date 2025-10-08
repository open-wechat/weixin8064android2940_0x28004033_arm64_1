package com.tencent.mm.plugin.label.ui.searchContact;

import android.content.Intent;
import android.view.View;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f134858d;

    public c(d dVar) {
        this.f134858d = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/searchContact/ContactDataItem$fillingViewItem$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        d3 d3Var = this.f134858d.f134865m;
        intent.putExtra("Contact_User", d3Var != null ? d3Var.h1() : null);
        intent.putExtra("CONTACT_INFO_UI_SOURCE", 62);
        oq4.l.j(view.getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/label/ui/searchContact/ContactDataItem$fillingViewItem$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
