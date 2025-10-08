package com.tencent.mm.ui.contact;

import android.app.Activity;
import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.ui.contact.OpenIMAddressUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class k7 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ OpenIMAddressUI.OpenIMAddressUIFragment f194053d;

    public k7(OpenIMAddressUI.OpenIMAddressUIFragment openIMAddressUIFragment) {
        this.f194053d = openIMAddressUIFragment;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        OpenIMAddressUI.OpenIMAddressUIFragment openIMAddressUIFragment = this.f194053d;
        if (itemId == 1 || itemId == 2) {
            OpenIMAddressUI.OpenIMAddressUIFragment.O(openIMAddressUIFragment, openIMAddressUIFragment.f193597h, true);
            return;
        }
        if (itemId != 7) {
            return;
        }
        String str = openIMAddressUIFragment.f193597h;
        openIMAddressUIFragment.getClass();
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(str, true);
        if (d3VarN.u2()) {
            Intent intent = new Intent();
            intent.setClass(openIMAddressUIFragment.getContext(), ContactRemarkInfoModUI.class);
            intent.putExtra("Contact_User", d3VarN.h1());
            intent.putExtra("view_mode", true);
            Activity context = openIMAddressUIFragment.getContext();
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/ui/contact/OpenIMAddressUI$OpenIMAddressUIFragment", "viewRemarkInfo", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/ui/contact/OpenIMAddressUI$OpenIMAddressUIFragment", "viewRemarkInfo", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }
}
