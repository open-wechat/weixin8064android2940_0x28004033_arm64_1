package com.tencent.mm.plugin.fav.ui;

import android.app.Activity;
import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.oj;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.al2;
import wq4.tl0;
import wq4.um2;

/* loaded from: classes13.dex */
public abstract class ob {
    public static void a(Activity activity, List list, nb nbVar, int i16) {
        if (list == null || list.isEmpty()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FavoriteMenuHelper", "batchDelFavItems() :%s", Integer.valueOf(list.size()));
        rg0.j1.e().j(new lb(list, i16, nbVar, tw4.e1.P(activity, "", activity.getString(R.string.c_l), true, false, null)));
    }

    public static void b(Activity activity, List list, String str, String str2, String str3) {
        if (list == null || list.isEmpty() || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            return;
        }
        vz1.l2 l2Var = new vz1.l2();
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            vz1.d2 d2Var = (vz1.d2) it.next();
            if (!l2Var.c(d2Var)) {
                linkedList.add(d2Var);
            }
        }
        if (linkedList.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j(str3, "after filter, nothing", null);
            tw4.e1.S(activity, activity.getString(R.string.cck));
            return;
        }
        com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(activity, "", activity.getString(R.string.cax), true, false, null);
        y5 y5Var = new y5();
        y5Var.f95940b = str2;
        y5Var.f95941c = str;
        y5Var.f95943e = linkedList;
        q5.h(activity, y5Var, new mb(r3VarP, activity, str2, linkedList));
    }

    public static int c(int i16) {
        if (i16 == 1) {
            return 4;
        }
        if (i16 == 2) {
            return 0;
        }
        if (i16 == 16) {
            return 11;
        }
        if (i16 == 4) {
            return 1;
        }
        if (i16 == 14) {
            return 13;
        }
        if (i16 == 6) {
            return 9;
        }
        return i16 == 8 ? 3 : 2;
    }

    public static void d(Activity activity, Intent intent) throws ClassNotFoundException {
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(43, 34, 188, intent);
        }
        vz1.o1.C0(activity, ".ui.FavFinderFilterUI", intent, null);
    }

    public static void e(Activity activity, boolean z16, Intent intent) {
        Bundle bundle = !oj.C() ? ActivityOptions.makeSceneTransitionAnimation(activity, new Pair[0]).toBundle() : null;
        if (!z16) {
            vz1.o1.C0(activity, ".ui.FavSearchUI", intent, bundle);
        } else {
            intent.putExtra("key_search_type", 2);
            vz1.o1.D0(activity, ".ui.FavSearchUI", intent, 4103, bundle);
        }
    }

    public static void f(Context context, String str, List list, boolean z16) {
        tl0 tl0Var;
        um2 shareObj;
        if (str == null || list == null) {
            return;
        }
        long j16 = !z16 ? 2L : 1L;
        al2 al2VarJ3 = null;
        if (context instanceof FavFinderFilterUI) {
            Object obj = ((FavFinderFilterUI) context).f94806g;
            if (obj == null) {
                kotlin.jvm.internal.o.o("mGlobalFavFragment");
                throw null;
            }
            Fragment fragment = obj instanceof Fragment ? (Fragment) obj : null;
            if (fragment != null) {
                ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).getClass();
                jz jzVar = (jz) d05.z.f207384a.b(fragment).e(jz.class);
                if (jzVar != null) {
                    al2VarJ3 = jzVar.J3();
                }
            }
        }
        al2 al2Var = al2VarJ3;
        String receiver = str.replace(',', ';');
        Iterator it = list.iterator();
        while (it.hasNext()) {
            vz1.d2 d2Var = (vz1.d2) it.next();
            if (d2Var.field_type == 20 && (tl0Var = d2Var.field_favProto) != null && (shareObj = tl0Var.M) != null) {
                ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).getClass();
                kotlin.jvm.internal.o.g(shareObj, "shareObj");
                kotlin.jvm.internal.o.g(receiver, "receiver");
                ((fk2.f3) bv4.n0.c(fk2.f3.class)).sd(shareObj, 9, j16, receiver, al2Var, 1L);
            }
        }
    }

    public static boolean g(Context context, int i16, com.tencent.mm.plugin.fav.ui.adapter.c cVar, vz1.d2 d2Var) {
        cn.a aVarA;
        cn.a aVarA2;
        c3 c3Var = c3.f94974a;
        if (i16 != 4105) {
            if (i16 != 4106) {
                return false;
            }
            Intent intent = new Intent();
            intent.putExtra("Select_Conv_Type", 3);
            intent.putExtra("scene_from", 1);
            intent.putExtra("mutil_select_is_ret", true);
            if (d2Var != null) {
                intent.putExtra("select_fav_local_id", d2Var.field_localId);
                if (d2Var.f387299u1) {
                    intent.putExtra("select_fav_fake_local_id", d2Var.f387301w1);
                }
                if (d2Var.field_type == 19) {
                    intent.putExtra("appbrand_params", b0.b(d2Var));
                }
                ((g02.u0) ((vz1.t3) bv4.n0.c(vz1.t3.class))).ga(Long.valueOf(d2Var.field_localId));
            }
            if (d2Var != null && c(d2Var.field_type) != -1) {
                intent.putExtra("Retr_Msg_Type", c(d2Var.field_type));
                if (c3Var.b(d2Var) && (aVarA = c3Var.a(d2Var, 301)) != null) {
                    ds2.b0 b0Var = (ds2.b0) bv4.n0.c(ds2.b0.class);
                    ds2.r rVarA = ds2.r.a(4106);
                    rVarA.f215819d.f215830a = 6;
                    ((b45.d0) b0Var).da(context, aVarA, rVarA);
                    return true;
                }
            }
            intent.putExtra("scene_from", 1);
            vz1.b3.c(intent, d2Var);
            if (d2Var != null && d2Var.field_favProto != null && !com.tencent.mm.sdk.platformtools.x8.K0(d2Var.field_xml) && d2Var.field_type == 18) {
                a80.k kVar = (a80.k) bv4.n0.c(a80.k.class);
                tl0 tl0Var = d2Var.field_favProto;
                intent.putExtra("Retr_Msg_content", ((mh3.z) kVar).Ca(tl0Var.f410846q, tl0Var.f410848s, tl0Var));
                intent.putExtra("content_type_forward_to_wework", 13);
            }
            oq4.l.v(context, ".ui.transmit.SelectConversationUI", intent, 4106);
            return true;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("Select_Conv_Type", 3);
        intent2.putExtra("scene_from", 1);
        intent2.putExtra("mutil_select_is_ret", true);
        if (cVar.k() == 1) {
            vz1.d2 d2Var2 = (vz1.d2) ((LinkedList) cVar.j(false)).get(0);
            intent2.putExtra("select_fav_local_id", d2Var2.field_localId);
            if (d2Var2.f387299u1) {
                intent2.putExtra("select_fav_fake_local_id", d2Var2.f387301w1);
            }
            if (c(d2Var2.field_type) != -1) {
                intent2.putExtra("Retr_Msg_Type", c(d2Var2.field_type));
            }
            ((g02.u0) ((vz1.t3) bv4.n0.c(vz1.t3.class))).ga(Long.valueOf(d2Var2.field_localId));
            if (((LinkedList) cVar.j(false)).get(0) != null && ((vz1.d2) ((LinkedList) cVar.j(false)).get(0)).field_type == 3) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteMenuHelper", "[shareFavToFriRequest] select first is FAV_ITEM_TYPE_VOICE", null);
                tw4.e1.S(context, context.getString(R.string.cck));
                return false;
            }
            if (c3Var.b(d2Var2) && (aVarA2 = c3Var.a(d2Var2, 301)) != null) {
                ds2.b0 b0Var2 = (ds2.b0) bv4.n0.c(ds2.b0.class);
                ds2.r rVarA2 = ds2.r.a(4105);
                rVarA2.f215819d.f215830a = 6;
                ((b45.d0) b0Var2).da(context, aVarA2, rVarA2);
                return true;
            }
        } else {
            intent2.putExtra("Retr_Msg_Type", 17);
            vz1.l2 l2Var = new vz1.l2();
            int i17 = 0;
            for (vz1.d2 d2Var3 : cVar.j(false)) {
                if (!l2Var.c(d2Var3)) {
                    i17++;
                    if (d2Var3 != null) {
                        ((g02.u0) ((vz1.t3) bv4.n0.c(vz1.t3.class))).ga(Long.valueOf(d2Var3.field_localId));
                    }
                }
            }
            intent2.putExtra("select_count", i17);
        }
        vz1.b3.c(intent2, d2Var);
        oq4.l.v(context, ".ui.transmit.SelectConversationUI", intent2, 4105);
        return true;
    }

    public static boolean h(Context context, int i16, List list) {
        cn.a aVarA;
        String str;
        cn.a aVarA2;
        c3 c3Var = c3.f94974a;
        if (i16 != 4105) {
            if (i16 != 4106) {
                return false;
            }
            vz1.d2 d2Var = (vz1.d2) list.get(0);
            if (c3Var.b(d2Var) && (aVarA = c3Var.a(d2Var, 301)) != null) {
                ds2.b0 b0Var = (ds2.b0) bv4.n0.c(ds2.b0.class);
                ds2.r rVarA = ds2.r.a(4106);
                rVarA.f215819d.f215830a = 6;
                ((b45.d0) b0Var).da(context, aVarA, rVarA);
                return true;
            }
            Intent intent = new Intent();
            intent.putExtra("Select_Conv_Type", 3);
            intent.putExtra("scene_from", 1);
            intent.putExtra("mutil_select_is_ret", true);
            if (d2Var != null) {
                intent.putExtra("select_fav_local_id", d2Var.field_localId);
                if (d2Var.f387299u1) {
                    intent.putExtra("select_fav_fake_local_id", d2Var.f387301w1);
                }
                if (d2Var.field_type == 19) {
                    intent.putExtra("appbrand_params", b0.b(d2Var));
                }
                ((g02.u0) ((vz1.t3) bv4.n0.c(vz1.t3.class))).ga(Long.valueOf(d2Var.field_localId));
            }
            if (d2Var != null && c(d2Var.field_type) != -1) {
                intent.putExtra("Retr_Msg_Type", c(d2Var.field_type));
            }
            intent.putExtra("scene_from", 1);
            oq4.l.v(context, ".ui.transmit.SelectConversationUI", intent, 4106);
            return true;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("Select_Conv_Type", 3);
        intent2.putExtra("scene_from", 1);
        intent2.putExtra("mutil_select_is_ret", true);
        if (list.size() == 1) {
            vz1.d2 d2Var2 = (vz1.d2) list.get(0);
            str = ".ui.transmit.SelectConversationUI";
            intent2.putExtra("select_fav_local_id", d2Var2.field_localId);
            if (d2Var2.f387299u1) {
                intent2.putExtra("select_fav_fake_local_id", d2Var2.f387301w1);
            }
            if (c(d2Var2.field_type) != -1) {
                intent2.putExtra("Retr_Msg_Type", c(d2Var2.field_type));
            }
            ((g02.u0) ((vz1.t3) bv4.n0.c(vz1.t3.class))).ga(Long.valueOf(d2Var2.field_localId));
            if (list.get(0) != null && ((vz1.d2) list.get(0)).field_type == 3) {
                tw4.e1.S(context, context.getString(R.string.cck));
                return false;
            }
            if (c3Var.b(d2Var2) && (aVarA2 = c3Var.a(d2Var2, 301)) != null) {
                ds2.b0 b0Var2 = (ds2.b0) bv4.n0.c(ds2.b0.class);
                ds2.r rVarA2 = ds2.r.a(4105);
                rVarA2.f215819d.f215830a = 6;
                ((b45.d0) b0Var2).da(context, aVarA2, rVarA2);
                return true;
            }
        } else {
            str = ".ui.transmit.SelectConversationUI";
            intent2.putExtra("Retr_Msg_Type", 17);
            vz1.l2 l2Var = new vz1.l2();
            Iterator it = list.iterator();
            int i17 = 0;
            while (it.hasNext()) {
                vz1.d2 d2Var3 = (vz1.d2) it.next();
                if (!l2Var.c(d2Var3)) {
                    i17++;
                    if (d2Var3 != null) {
                        ((g02.u0) ((vz1.t3) bv4.n0.c(vz1.t3.class))).ga(Long.valueOf(d2Var3.field_localId));
                    }
                }
            }
            intent2.putExtra("select_count", i17);
        }
        oq4.l.v(context, str, intent2, 4105);
        return true;
    }
}
