package com.tencent.mm.plugin.scanner.ui;

import android.content.Intent;
import android.provider.ContactsContract;
import java.util.ArrayList;
import java.util.Collections;
import nt0.ub;

/* loaded from: classes9.dex */
public class j4 implements tw4.c1 {

    /* renamed from: a */
    public final /* synthetic */ VcardContactUI f150236a;

    public j4(VcardContactUI vcardContactUI) {
        this.f150236a = vcardContactUI;
    }

    @Override // tw4.c1
    public void l(int i16) {
        VcardContactUI vcardContactUI = this.f150236a;
        if (i16 == 0) {
            ub.d().a(10238, 1);
            Intent intent = new Intent("android.intent.action.INSERT", ContactsContract.Contacts.CONTENT_URI);
            VcardContactUI.M6(vcardContactUI, intent);
            VcardContactUI vcardContactUI2 = this.f150236a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(vcardContactUI2, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/VcardContactUI$4", "onClick", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            vcardContactUI2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(vcardContactUI2, "com/tencent/mm/plugin/scanner/ui/VcardContactUI$4", "onClick", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        if (i16 != 1) {
            return;
        }
        ub.d().a(10239, 1);
        Intent intent2 = new Intent("android.intent.action.INSERT_OR_EDIT", ContactsContract.Contacts.CONTENT_URI);
        intent2.setType("vnd.android.cursor.item/person");
        VcardContactUI.M6(vcardContactUI, intent2);
        VcardContactUI vcardContactUI3 = this.f150236a;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent2);
        Collections.reverse(arrayList2);
        ie0.a.d(vcardContactUI3, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/ui/VcardContactUI$4", "onClick", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        vcardContactUI3.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(vcardContactUI3, "com/tencent/mm/plugin/scanner/ui/VcardContactUI$4", "onClick", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
