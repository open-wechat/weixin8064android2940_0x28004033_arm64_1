package h05;

import android.app.Activity;
import android.content.Intent;
import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.contact.ContactRemarkInfoModUI;
import com.tencent.mm.ui.contact.address.MvvmAddressUIFragment;
import java.util.ArrayList;
import java.util.Collections;
import nt0.b2;
import nt0.kc;
import qp4.m1;
import qr.b1;
import r53.i3;
import rg0.j1;
import tw4.t4;

/* loaded from: classes.dex */
public final class k implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final g f257313d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MvvmAddressUIFragment f257314e;

    public k(MvvmAddressUIFragment mvvmAddressUIFragment, g dataItem, int i16) {
        kotlin.jvm.internal.o.g(dataItem, "dataItem");
        this.f257314e = mvvmAddressUIFragment;
        this.f257313d = dataItem;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem != null) {
            int itemId = menuItem.getItemId();
            g gVar = this.f257313d;
            MvvmAddressUIFragment mvvmAddressUIFragment = this.f257314e;
            if (itemId == 1 || itemId == 2) {
                d3 d3Var = gVar.f257296d;
                int i17 = MvvmAddressUIFragment.S;
                mvvmAddressUIFragment.getClass();
                d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(d3Var.h1(), true);
                d3VarN.s3();
                b2.e0(d3VarN, true);
                ((u1) ((i3) j1.s(i3.class))).fa().o0(d3VarN.h1(), d3VarN);
                return;
            }
            if (itemId != 7) {
                if (itemId != 8) {
                    return;
                }
                ((l80.h) ((b1) n0.c(b1.class))).Ia(x8.G1(gVar.f257296d.h1()) + '-' + m1.d("yyyy-MM-dd_HH:mm:ss", kc.e()) + ".txt", gVar.f257296d);
                return;
            }
            d3 d3Var2 = gVar.f257296d;
            int i18 = MvvmAddressUIFragment.S;
            Activity context = mvvmAddressUIFragment.getContext();
            if (context == null || !d3Var2.u2()) {
                return;
            }
            Intent intent = new Intent();
            intent.setClass(context, ContactRemarkInfoModUI.class);
            intent.putExtra("Contact_User", d3Var2.h1());
            intent.putExtra("view_mode", true);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/ui/contact/address/MvvmAddressUIFragment", "viewRemarkInfo", "(Lcom/tencent/mm/storage/Contact;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/ui/contact/address/MvvmAddressUIFragment", "viewRemarkInfo", "(Lcom/tencent/mm/storage/Contact;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }
}
