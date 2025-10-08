package com.tencent.mm.ui.contact.item;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class y implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f194021d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f194022e;

    public y(z zVar, u uVar, Context context) {
        this.f194021d = uVar;
        this.f194022e = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/item/ContactViewItemDelegate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        u uVar = this.f194021d;
        intent.putExtra("Contact_User", uVar.f193896y);
        intent.putExtra("Contact_Scene", 3);
        intent.putExtra("CONTACT_INFO_UI_SOURCE", 4);
        if (!x8.K0(uVar.f193896y)) {
            oq4.l.j(this.f194022e, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        }
        ie0.a.h(this, "com/tencent/mm/ui/contact/item/ContactViewItemDelegate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
