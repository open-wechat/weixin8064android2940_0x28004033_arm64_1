package com.tencent.mm.ui.contact;

import android.app.Activity;
import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.ui.contact.AddressUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class k implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AddressUI.AddressUIFragment f194047d;

    public k(AddressUI.AddressUIFragment addressUIFragment) {
        this.f194047d = addressUIFragment;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        AddressUI.AddressUIFragment addressUIFragment = this.f194047d;
        if (itemId == 1 || itemId == 2) {
            AddressUI.AddressUIFragment.d0(addressUIFragment, addressUIFragment.f193383u, true);
            return;
        }
        if (itemId != 7) {
            return;
        }
        String str = addressUIFragment.f193383u;
        addressUIFragment.getClass();
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(str, true);
        if (d3VarN.u2()) {
            Intent intent = new Intent();
            intent.setClass(addressUIFragment.getContext(), ContactRemarkInfoModUI.class);
            intent.putExtra("Contact_User", d3VarN.h1());
            intent.putExtra("view_mode", true);
            Activity context = addressUIFragment.getContext();
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/ui/contact/AddressUI$AddressUIFragment", "viewRemarkInfo", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/ui/contact/AddressUI$AddressUIFragment", "viewRemarkInfo", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }
}
