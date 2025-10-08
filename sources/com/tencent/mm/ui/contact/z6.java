package com.tencent.mm.ui.contact;

import android.content.Intent;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class z6 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ String f194330d;

    /* renamed from: e */
    public final /* synthetic */ a7 f194331e;

    public z6(a7 a7Var, String str) {
        this.f194331e = a7Var;
        this.f194330d = str;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        Intent intent = new Intent();
        a7 a7Var = this.f194331e;
        intent.setClass(a7Var.f193659d.getContext(), ContactRemarkInfoModUI.class);
        intent.putExtra("Contact_User", this.f194330d);
        intent.putExtra("view_mode", true);
        AppCompatActivity context = a7Var.f193659d.getContext();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/ui/contact/OnlyChatContactMgrUI$3$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/ui/contact/OnlyChatContactMgrUI$3$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
