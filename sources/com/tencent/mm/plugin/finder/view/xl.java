package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.finder_page_exposeStruct;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wq4.al2;
import wq4.au0;
import wq4.mj6;
import wq4.pj6;
import wq4.rg2;
import wq4.s11;
import wq4.yp3;
import wq4.ys2;

/* loaded from: classes9.dex */
public final class xl {

    /* renamed from: a */
    public static final xl f125343a = new xl();

    /* renamed from: b */
    public static int f125344b = 1;

    /* renamed from: c */
    public static int f125345c = 1;

    /* JADX WARN: Removed duplicated region for block: B:223:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x05f5  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x05fb  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x060f  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x06bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(com.tencent.mm.plugin.finder.view.xl r72, android.view.View r73, android.os.Bundle r74, boolean r75, di5.l r76) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1909
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.xl.a(com.tencent.mm.plugin.finder.view.xl, android.view.View, android.os.Bundle, boolean, di5.l):void");
    }

    public void b(pp2.ua contact, Intent intent) {
        kotlin.jvm.internal.o.g(contact, "contact");
        kotlin.jvm.internal.o.g(intent, "intent");
        b32.s1 s1Var = (b32.s1) contact;
        intent.putExtra("Username", s1Var.O0());
        intent.putExtra("Avatar", s1Var.getAvatarUrl());
        intent.putExtra("Nickname", s1Var.J0());
        intent.putExtra("Sex", s1Var.K0());
        intent.putExtra("contactId", s1Var.systemRowid);
        au0 au0Var = s1Var.field_extInfo;
        String string = au0Var != null ? au0Var.getString(1) : null;
        if (string == null) {
            string = "";
        }
        intent.putExtra("Province", string);
        au0 au0Var2 = s1Var.field_extInfo;
        String string2 = au0Var2 != null ? au0Var2.getString(2) : null;
        if (string2 == null) {
            string2 = "";
        }
        intent.putExtra("City", string2);
        au0 au0Var3 = s1Var.field_extInfo;
        if (au0Var3 == null) {
            au0Var3 = new au0();
        }
        String string3 = au0Var3.getString(0);
        intent.putExtra("Country", string3 != null ? string3 : "");
        intent.putExtra("Signature", s1Var.L0());
    }

    public final int c(int i16) {
        switch (i16) {
            case 0:
            default:
                return 0;
            case 1:
                return 7;
            case 2:
                return 4;
            case 3:
                return 3;
            case 4:
                return 2;
            case 5:
                return 5;
            case 6:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
                return 8;
            case 7:
                return 9;
            case 8:
                return 10;
            case 9:
            case 10:
            case 11:
            case 12:
                return 11;
            case 13:
            case 14:
            case 15:
                return 12;
            case 21:
                return 14;
        }
    }

    public final void d(Context context, int i16, boolean z16, long j16) {
        al2 al2VarJ3;
        String strYa;
        String string;
        String string2;
        if (context instanceof MMFinderUI) {
            AppCompatActivity activity = (AppCompatActivity) context;
            kotlin.jvm.internal.o.g(activity, "activity");
            al2VarJ3 = ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3();
        } else {
            al2VarJ3 = null;
        }
        finder_page_exposeStruct finder_page_exposestruct = new finder_page_exposeStruct();
        if (al2VarJ3 == null || (strYa = al2VarJ3.getString(0)) == null) {
            strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        }
        finder_page_exposestruct.f60200d = finder_page_exposestruct.b("sessionid", strYa, true);
        String str = "";
        if (al2VarJ3 == null || (string = al2VarJ3.getString(1)) == null) {
            string = "";
        }
        finder_page_exposestruct.f60201e = finder_page_exposestruct.b("findercontextid", string, true);
        if (al2VarJ3 != null && (string2 = al2VarJ3.getString(2)) != null) {
            str = string2;
        }
        finder_page_exposestruct.f60207k = finder_page_exposestruct.b("clicktabcontextid", str, true);
        finder_page_exposestruct.f60208l = finder_page_exposestruct.b("ref_commentscene", String.valueOf(al2VarJ3 != null ? al2VarJ3.getInteger(7) : 0), true);
        finder_page_exposestruct.f60202f = finder_page_exposestruct.b("commentscene", "97", true);
        finder_page_exposestruct.f60206j = finder_page_exposestruct.b("udf_kv", "{\"scene\":" + i16 + '}', true);
        finder_page_exposestruct.f60203g = !z16 ? 1 : 0;
        finder_page_exposestruct.f60204h = finder_page_exposestruct.b("event_time", String.valueOf(nt0.kc.c()), true);
        finder_page_exposestruct.f60209m = j16;
        finder_page_exposestruct.k();
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).Dg(finder_page_exposestruct);
    }

    public final void e(String field_username, Bundle bundle) {
        if (field_username == null || field_username.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderWxProfileHelper", "[saveMsgStrangerContact] msgUsername is null", null);
            return;
        }
        b32.s1 s1Var = new b32.s1();
        String string = bundle.getString("Username", "");
        kotlin.jvm.internal.o.f(string, "getString(...)");
        s1Var.field_username = string;
        String string2 = bundle.getString("Nickname", "");
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        s1Var.field_nickname = string2;
        int i16 = bundle.getInt("Sex", 0);
        au0 au0Var = s1Var.field_extInfo;
        if (au0Var == null) {
            au0Var = new au0();
        }
        au0Var.set(3, Integer.valueOf(i16));
        s1Var.field_extInfo = au0Var;
        String string3 = bundle.getString("Signature", "");
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        s1Var.field_signature = string3;
        String string4 = bundle.getString("Province", "");
        kotlin.jvm.internal.o.f(string4, "getString(...)");
        au0 au0Var2 = s1Var.field_extInfo;
        if (au0Var2 == null) {
            au0Var2 = new au0();
        }
        au0Var2.set(1, string4);
        s1Var.field_extInfo = au0Var2;
        String string5 = bundle.getString("City", "");
        kotlin.jvm.internal.o.f(string5, "getString(...)");
        au0 au0Var3 = s1Var.field_extInfo;
        if (au0Var3 == null) {
            au0Var3 = new au0();
        }
        au0Var3.set(2, string5);
        s1Var.field_extInfo = au0Var3;
        String string6 = bundle.getString("Avatar", "");
        kotlin.jvm.internal.o.f(string6, "getString(...)");
        s1Var.field_avatarUrl = string6;
        String string7 = bundle.getString("Country", "");
        kotlin.jvm.internal.o.f(string7, "getString(...)");
        au0 au0Var4 = s1Var.field_extInfo;
        if (au0Var4 == null) {
            au0Var4 = new au0();
        }
        au0Var4.set(0, string7);
        s1Var.field_extInfo = au0Var4;
        kotlin.jvm.internal.o.g(field_username, "field_username");
        s1Var.field_username = field_username;
        boolean z16 = s1Var.getAvatarUrl().length() == 0;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderWxProfileHelper", "nickname=" + s1Var.G0() + " avatarUrl is null. username=" + s1Var.O0(), null);
        }
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).Zd().R0(s1Var, !z16);
    }

    /* JADX WARN: Removed duplicated region for block: B:413:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:542:0x05cb  */
    /* JADX WARN: Removed duplicated region for block: B:569:0x0668  */
    /* JADX WARN: Removed duplicated region for block: B:621:0x0806  */
    /* JADX WARN: Removed duplicated region for block: B:654:0x08e3  */
    /* JADX WARN: Removed duplicated region for block: B:668:0x0952  */
    /* JADX WARN: Removed duplicated region for block: B:672:0x095b  */
    /* JADX WARN: Removed duplicated region for block: B:674:0x095e  */
    /* JADX WARN: Removed duplicated region for block: B:675:0x0960  */
    /* JADX WARN: Removed duplicated region for block: B:677:0x0964  */
    /* JADX WARN: Removed duplicated region for block: B:682:0x096e  */
    /* JADX WARN: Removed duplicated region for block: B:683:0x0971  */
    /* JADX WARN: Removed duplicated region for block: B:686:0x0979  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.plugin.finder.view.w2 f(android.content.Context r52, android.content.Intent r53, int r54, di5.l r55) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2501
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.xl.f(android.content.Context, android.content.Intent, int, di5.l):com.tencent.mm.plugin.finder.view.w2");
    }

    public void g(Context context, Intent intent, int i16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        f(context, intent, i16, new el(context));
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(android.view.View r26, android.os.Bundle r27) {
        /*
            Method dump skipped, instructions count: 724
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.xl.h(android.view.View, android.os.Bundle):void");
    }

    public final void i(View view, Bundle bundle) {
        mj6 mj6Var;
        xl xlVar;
        int i16;
        String string;
        String strE0;
        String str;
        String string2;
        char c16;
        String string3;
        String username;
        int i17;
        int i18;
        FinderContact finderContact;
        FinderAuthInfo authInfo;
        FinderContact finderContact2;
        ys2 ys2Var;
        LinkedList list;
        rg2 rg2Var;
        View viewFindViewById = view.findViewById(R.id.caq);
        View viewFindViewById2 = view.findViewById(R.id.jk2);
        FinderHalfContactFinderItem finderHalfContactFinderItem = (FinderHalfContactFinderItem) view.findViewById(R.id.car);
        FinderHalfContactItem finderHalfContactItem = (FinderHalfContactItem) view.findViewById(R.id.cfi);
        Context context = view.getContext();
        String string4 = context.getString(R.string.f8e);
        kotlin.jvm.internal.o.f(string4, "getString(...)");
        finderHalfContactFinderItem.setTitle(string4);
        String string5 = context.getString(R.string.f19);
        kotlin.jvm.internal.o.f(string5, "getString(...)");
        finderHalfContactItem.setTitle(string5);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderWxProfileApi", "updateWxProfileFinderEntry", "(Landroid/view/View;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/view/FinderWxProfileApi", "updateWxProfileFinderEntry", "(Landroid/view/View;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        String string6 = bundle != null ? bundle.getString("UserPreviewInfo", "") : null;
        if (string6 == null) {
            string6 = "";
        }
        if (string6.length() > 0) {
            mj6 mj6Var2 = new mj6();
            byte[] bArrC = vc5.e.c(string6);
            if (bArrC == null) {
                mj6Var2 = null;
                mj6Var = mj6Var2;
            } else {
                try {
                    mj6Var2.parseFrom(bArrC);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
                mj6Var = mj6Var2;
            }
        } else {
            mj6Var = null;
        }
        String string7 = bundle != null ? bundle.getString("V5UserName", "") : null;
        String str2 = string7 == null ? "" : string7;
        String string8 = bundle != null ? bundle.getString("Nickname", "") : null;
        String str3 = string8 == null ? "" : string8;
        if (bundle != null) {
            i16 = bundle.getInt("FromScene_WXPROFILE", 0);
            xlVar = this;
        } else {
            xlVar = this;
            i16 = 0;
        }
        int iC = xlVar.c(i16);
        int i19 = bundle != null ? bundle.getInt("key_entrance_type", -1) : -1;
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        if (mj6Var == null || (rg2Var = (rg2) mj6Var.getCustom(8)) == null || (string = rg2Var.getString(3)) == null) {
            string = "";
        }
        if (mj6Var == null || (ys2Var = (ys2) mj6Var.getCustom(5)) == null || (list = ys2Var.getList(0)) == null) {
            strE0 = "";
        } else {
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
            for (Iterator it = list.iterator(); it.hasNext(); it = it) {
                arrayList2.add(String.valueOf(((yp3) it.next()).getInteger(0)));
            }
            strE0 = ph5.n0.e0(arrayList2, ",", null, null, 0, null, null, 62, null);
        }
        oh5.l[] lVarArr = new oh5.l[9];
        if (al2VarJ3 != null) {
            str = str3;
            string2 = al2VarJ3.getString(0);
        } else {
            str = str3;
            string2 = null;
        }
        String str4 = str2;
        lVarArr[0] = new oh5.l("behaviour_session_id", string2);
        if (al2VarJ3 != null) {
            c16 = 1;
            string3 = al2VarJ3.getString(1);
        } else {
            c16 = 1;
            string3 = null;
        }
        lVarArr[c16] = new oh5.l("finder_context_id", string3);
        lVarArr[2] = new oh5.l("finder_tab_context_id", al2VarJ3 != null ? al2VarJ3.getString(2) : null);
        lVarArr[3] = new oh5.l("half_screen_source", Integer.valueOf(i16));
        if (mj6Var == null || (finderContact2 = (FinderContact) mj6Var.getCustom(0)) == null || (username = finderContact2.getUsername()) == null) {
            username = "";
        }
        lVarArr[4] = new oh5.l("author_finder_username", username);
        lVarArr[5] = new oh5.l("poiid", string);
        lVarArr[6] = new oh5.l("module_report", strE0);
        lVarArr[7] = new oh5.l("auth_type", Integer.valueOf((mj6Var == null || (finderContact = (FinderContact) mj6Var.getCustom(0)) == null || (authInfo = finderContact.getAuthInfo()) == null) ? 0 : authInfo.getAuthIconType()));
        lVarArr[8] = new oh5.l("comment_scene", 97);
        Map mapJ = ph5.c1.j(lVarArr);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(view, "wx_personal_card_half_screen");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(view, 32, 25496);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Xd(view, mapJ);
        if (mj6Var != null) {
            TextView textView = (TextView) view.findViewById(R.id.mlu);
            if (textView != null) {
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(textView, "wx_personal_card_letter_cell");
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(textView, 40, 25496);
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Xd(textView, mapJ);
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            int i26 = i16;
            String str5 = str;
            int i27 = i19;
            ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/finder/view/FinderWxProfileApi", "updateWxProfileFinderEntry", "(Landroid/view/View;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/view/FinderWxProfileApi", "updateWxProfileFinderEntry", "(Landroid/view/View;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
            h0Var.f292782d = "";
            if (((FinderContact) mj6Var.getCustom(0)) == null) {
                finderHalfContactFinderItem.setVisibility(8);
                i18 = 3;
                i17 = 1;
            } else {
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(finderHalfContactFinderItem, "wx_personal_card_finder_cell");
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(finderHalfContactFinderItem, 40, 25496);
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Xd(finderHalfContactFinderItem, mapJ);
                finderHalfContactFinderItem.setVisibility(0);
                i17 = 1;
                if (mj6Var.getInteger(1) == 0) {
                    finderHalfContactFinderItem.b(mj6Var);
                } else {
                    finderHalfContactFinderItem.b(null);
                }
                FinderContact finderContact3 = (FinderContact) mj6Var.getCustom(0);
                String username2 = finderContact3 != null ? finderContact3.getUsername() : null;
                if (username2 == null) {
                    username2 = "";
                }
                h0Var.f292782d = username2;
                i18 = 3;
            }
            if (mj6Var.getInteger(i18) == i17) {
                finderHalfContactItem.setVisibility(0);
                if (finderHalfContactFinderItem.getVisibility() == 0) {
                    finderHalfContactItem.f123346f = null;
                    finderHalfContactItem.b();
                } else {
                    pj6 pj6Var = new pj6();
                    LinkedList list2 = pj6Var.getList(i17);
                    s11 s11Var = (s11) mj6Var.getCustom(4);
                    List list3 = s11Var != null ? s11Var.getList(i17) : null;
                    if (list3 == null) {
                        list3 = ph5.p0.f327427d;
                    }
                    list2.addAll(list3);
                    finderHalfContactItem.f123346f = pj6Var;
                    finderHalfContactItem.b();
                }
            } else {
                finderHalfContactItem.setVisibility(8);
            }
            finderHalfContactFinderItem.setOnClickListener(new vl(h0Var, i27, i26, mj6Var, iC, context));
            finderHalfContactItem.setOnClickListener(new wl(str4, context, str5));
            if (finderHalfContactFinderItem.getVisibility() == 0 && finderHalfContactItem.getVisibility() == 0) {
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/view/FinderWxProfileApi", "updateWxProfileFinderEntry", "(Landroid/view/View;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/view/FinderWxProfileApi", "updateWxProfileFinderEntry", "(Landroid/view/View;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById2, arrayList5.toArray(), "com/tencent/mm/plugin/finder/view/FinderWxProfileApi", "updateWxProfileFinderEntry", "(Landroid/view/View;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/view/FinderWxProfileApi", "updateWxProfileFinderEntry", "(Landroid/view/View;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (finderHalfContactFinderItem.getVisibility() == 8 && finderHalfContactItem.getVisibility() == 8) {
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(8);
                Collections.reverse(arrayList6);
                ie0.a.d(viewFindViewById, arrayList6.toArray(), "com/tencent/mm/plugin/finder/view/FinderWxProfileApi", "updateWxProfileFinderEntry", "(Landroid/view/View;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/view/FinderWxProfileApi", "updateWxProfileFinderEntry", "(Landroid/view/View;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }

    public final void j(View view, Bundle bundle) throws Resources.NotFoundException {
        String string = bundle != null ? bundle.getString("UserPreviewInfo", "") : null;
        if (string == null) {
            string = "";
        }
        boolean z16 = true;
        if (string.length() == 0) {
            return;
        }
        mj6 mj6Var = new mj6();
        byte[] bArrC = vc5.e.c(string);
        if (bArrC == null) {
            mj6Var = null;
        } else {
            try {
                mj6Var.parseFrom(bArrC);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        if (mj6Var != null) {
            ys2 ys2Var = (ys2) mj6Var.getCustom(5);
            View viewFindViewById = view.findViewById(R.id.qk8);
            UserRelationshipTagTextView userRelationshipTagTextView = (UserRelationshipTagTextView) view.findViewById(R.id.qk7);
            kotlin.jvm.internal.o.d(userRelationshipTagTextView);
            int i16 = ys2Var != null && ys2Var.getInteger(2) == 1 ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(userRelationshipTagTextView, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderWxProfileApi", "updateWxProfileFinderRelationship", "(Landroid/view/View;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            userRelationshipTagTextView.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(userRelationshipTagTextView, "com/tencent/mm/plugin/finder/view/FinderWxProfileApi", "updateWxProfileFinderRelationship", "(Landroid/view/View;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (userRelationshipTagTextView.getVisibility() == 0) {
                ar arVar = ar.f123833e;
                int i17 = UserRelationshipTagTextView.f123775g;
                userRelationshipTagTextView.a(arVar, null);
            }
            UserRelationshipTagTextView userRelationshipTagTextView2 = (UserRelationshipTagTextView) view.findViewById(R.id.qk9);
            kotlin.jvm.internal.o.d(userRelationshipTagTextView2);
            int i18 = ys2Var != null && ys2Var.getInteger(1) == 1 ? 0 : 8;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i18));
            Collections.reverse(arrayList2);
            ie0.a.d(userRelationshipTagTextView2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/FinderWxProfileApi", "updateWxProfileFinderRelationship", "(Landroid/view/View;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            userRelationshipTagTextView2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(userRelationshipTagTextView2, "com/tencent/mm/plugin/finder/view/FinderWxProfileApi", "updateWxProfileFinderRelationship", "(Landroid/view/View;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (userRelationshipTagTextView2.getVisibility() == 0) {
                ar arVar2 = ar.f123832d;
                int i19 = UserRelationshipTagTextView.f123775g;
                userRelationshipTagTextView2.a(arVar2, null);
            }
            kotlin.jvm.internal.o.d(viewFindViewById);
            if (!(userRelationshipTagTextView.getVisibility() == 0)) {
                if (!(userRelationshipTagTextView2.getVisibility() == 0)) {
                    z16 = false;
                }
            }
            int i26 = z16 ? 0 : 8;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(Integer.valueOf(i26));
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/finder/view/FinderWxProfileApi", "updateWxProfileFinderRelationship", "(Landroid/view/View;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/view/FinderWxProfileApi", "updateWxProfileFinderRelationship", "(Landroid/view/View;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
