package com.tencent.mm.plugin.fav.ui.gallery;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.FavSearchUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import vz1.d2;
import vz1.f2;

/* loaded from: classes13.dex */
public class e0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f95346d;

    public e0(i0 i0Var) {
        this.f95346d = i0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws NoSuchAlgorithmException {
        int i16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/gallery/FavMediaHistoryGallery$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g1 g1Var = this.f95346d.f95374a;
        if (g1Var != null) {
            int iIntValue = ((Integer) view.getTag()).intValue();
            r1 r1Var = (r1) g1Var;
            r1Var.getClass();
            m2.j("MicroMsg.MediaHistoryGalleryPresenter", "[handleSelectedItem] type:%s", Integer.valueOf(iIntValue));
            ArrayList arrayList2 = l0.f95401a.f95407a;
            if (arrayList2 == null || arrayList2.size() == 0) {
                m2.j("MicroMsg.MediaHistoryGalleryPresenter", "handleSelectedItem() list == null", null);
            } else {
                boolean z16 = false;
                if (iIntValue == 0) {
                    i0 i0Var = (i0) r1Var.f95440a;
                    i0Var.getClass();
                    if (arrayList2.size() > 0) {
                        ArrayList arrayList3 = (ArrayList) i0Var.f95392s;
                        arrayList3.clear();
                        arrayList3.addAll(arrayList2);
                        Intent intent = new Intent();
                        intent.putExtra("Select_Conv_Type", 3);
                        intent.putExtra("mutil_select_is_ret", true);
                        if (arrayList3.size() == 1) {
                            j0 j0Var = (j0) arrayList2.get(0);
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
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            f2.d(((j0) it.next()).f95395a.field_localId, 1, 0, -1);
                        }
                        h0 h0Var = i0Var.f95388o;
                        if (h0Var != null) {
                            h0Var.i3(0, arrayList3.size());
                        }
                    }
                    ((i0) r1Var.f95440a).h();
                } else if (iIntValue == 1) {
                    i0 i0Var2 = (i0) r1Var.f95440a;
                    i0Var2.getClass();
                    if (arrayList2.size() > 0) {
                        ArrayList arrayList4 = new ArrayList();
                        HashSet hashSet = new HashSet();
                        Iterator it5 = arrayList2.iterator();
                        d2 d2Var = null;
                        while (it5.hasNext()) {
                            d2Var = ((j0) it5.next()).f95395a;
                            if (d2Var == null || !((i16 = d2Var.field_type) == 18 || i16 == 14)) {
                                arrayList4.add(d2Var);
                            } else {
                                hashSet.add(Long.valueOf(d2Var.field_localId));
                                z16 = true;
                            }
                        }
                        int size = arrayList4.size();
                        Activity activity = i0Var2.f95385l;
                        if (size != 0) {
                            tw4.e1.t(activity, activity.getString(R.string.c_i), "", new t(i0Var2, arrayList4, z16), null);
                        } else if (hashSet.size() >= 2) {
                            FavSearchUI.V6(activity);
                        } else {
                            com.tencent.mm.ui.widget.dialog.r1 r1Var2 = new com.tencent.mm.ui.widget.dialog.r1(activity);
                            r1Var2.g(activity.getString(R.string.c_j));
                            r1Var2.j(activity.getString(R.string.c_c));
                            r1Var2.n(activity.getString(R.string.caz));
                            r1Var2.c(new f0(i0Var2), new g0(i0Var2, d2Var));
                            r1Var2.o();
                        }
                    }
                    ((i0) r1Var.f95440a).h();
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/gallery/FavMediaHistoryGallery$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
