package com.tencent.mm.plugin.fav.ui.gallery;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.FavSearchUI;
import com.tencent.mm.vfs.w6;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import vz1.d2;
import vz1.f2;
import vz1.j2;
import vz1.t3;

/* loaded from: classes13.dex */
public class c0 implements a12.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f95338a;

    public c0(i0 i0Var) {
        this.f95338a = i0Var;
    }

    @Override // a12.i
    public void a() throws NoSuchAlgorithmException {
        ArrayList arrayList = l0.f95401a.f95407a;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        i0 i0Var = this.f95338a;
        ((ArrayList) i0Var.f95392s).clear();
        ((ArrayList) i0Var.f95392s).addAll(arrayList);
        Intent intent = new Intent();
        intent.putExtra("Select_Conv_Type", 3);
        intent.putExtra("mutil_select_is_ret", true);
        if (((ArrayList) i0Var.f95392s).size() == 1) {
            j0 j0Var = (j0) arrayList.get(0);
            String strU = vz1.o1.U(j0Var.f95396b);
            String strX = vz1.o1.x(j0Var.f95396b);
            if (w6.k(strU)) {
                intent.putExtra("image_path", strU);
            } else {
                intent.putExtra("image_path", strX);
            }
            intent.putExtra("Retr_Msg_Type", (j0Var.c() || j0Var.d()) ? 1 : 0);
            intent.putExtra("select_is_ret", true);
        } else {
            intent.putExtra("scene_from", 1);
            intent.putExtra("Retr_Msg_Type", 17);
        }
        oq4.l.v(i0Var.f95385l, ".ui.transmit.SelectConversationUI", intent, 1);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            f2.d(((j0) it.next()).f95395a.field_localId, 1, 0, -1);
        }
        h0 h0Var = i0Var.f95388o;
        if (h0Var != null) {
            h0Var.i3(0, ((ArrayList) i0Var.f95392s).size());
        }
    }

    @Override // a12.i
    public void b() {
        int i16;
        ArrayList arrayList = l0.f95401a.f95407a;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        boolean z16 = false;
        d2 d2Var = null;
        while (it.hasNext()) {
            d2Var = ((j0) it.next()).f95395a;
            if (d2Var == null || !((i16 = d2Var.field_type) == 18 || i16 == 14)) {
                arrayList2.add(d2Var);
            } else {
                hashSet.add(Long.valueOf(d2Var.field_localId));
                z16 = true;
            }
        }
        int size = arrayList2.size();
        i0 i0Var = this.f95338a;
        if (size != 0) {
            Activity activity = i0Var.f95385l;
            tw4.e1.t(activity, activity.getString(R.string.c_i), "", new b0(this, arrayList2, z16), null);
        } else {
            if (hashSet.size() >= 2) {
                FavSearchUI.V6(i0Var.f95385l);
                return;
            }
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(i0Var.f95385l);
            r1Var.g(i0Var.f95385l.getString(R.string.c_j));
            r1Var.j(i0Var.f95385l.getString(R.string.c_c));
            r1Var.n(i0Var.f95385l.getString(R.string.caz));
            r1Var.c(new y(this), new z(this, d2Var));
            r1Var.o();
        }
    }

    @Override // a12.i
    public void c() throws ClassNotFoundException {
        ArrayList arrayList = l0.f95401a.f95407a;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((j0) it.next()).f95395a);
        }
        if (arrayList2.size() <= 0) {
            return;
        }
        int size = arrayList2.size();
        i0 i0Var = this.f95338a;
        if (size <= 1) {
            d2 d2Var = (d2) arrayList2.get(0);
            Intent intent = new Intent();
            intent.putExtra("key_fav_scene", 3);
            intent.putExtra("key_fav_item_id", d2Var.field_localId);
            vz1.o1.D0(i0Var.f95385l, ".ui.FavTagEditUI", intent, 65535, null);
            j2.a("FavTagEditUI");
            g1 g1Var = i0Var.f95374a;
            if (g1Var != null) {
                ((r1) g1Var).getClass();
                if (l0.f95401a.f95408b) {
                    i0Var.h();
                    return;
                }
                return;
            }
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("key_fav_scene", 3);
        intent2.putExtra("key_fav_is_add_tag", true);
        ArrayList arrayList3 = new ArrayList();
        for (int i16 = 0; i16 < arrayList2.size(); i16++) {
            arrayList3.add(Integer.valueOf(((d2) arrayList2.get(i16)).field_id));
        }
        intent2.putExtra("key_fav_item_ids", arrayList3);
        intent2.putExtra("key_fav_need_show_tips", true);
        vz1.o1.D0(i0Var.f95385l, ".ui.FavTagEditUI", intent2, 4104, null);
        j2.a("FavTagEditUI");
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            d2 d2Var2 = (d2) it5.next();
            if (d2Var2 != null) {
                ((g02.u0) ((t3) bv4.n0.c(t3.class))).ga(Long.valueOf(d2Var2.field_localId));
            }
        }
        g1 g1Var2 = i0Var.f95374a;
        if (g1Var2 != null) {
            ((r1) g1Var2).getClass();
            if (l0.f95401a.f95408b) {
                i0Var.h();
            }
        }
    }
}
