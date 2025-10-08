package com.tencent.mm.plugin.profile;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import com.tencent.mm.storage.v9;
import com.tencent.mm.ui.gk;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import r53.i3;
import vr.v1;
import wq4.j50;
import wq4.t4;

/* loaded from: classes.dex */
public final class j1 {

    /* renamed from: a */
    public static final j1 f144791a = new j1();

    public static final String e(e2 e2Var, String str) {
        String strI0 = null;
        if (e2Var == null) {
            return null;
        }
        d3 d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(str, true);
        if (d3VarN != null && ((int) d3VarN.f61774x2) > 0) {
            strI0 = d3VarN.F0();
        }
        if (x8.K0(strI0)) {
            strI0 = e2Var.I0(str);
        }
        return (!x8.K0(strI0) || d3VarN == null) ? strI0 : d3VarN.k2();
    }

    public static final void j(Activity mActivity, e2 e2Var, String str) {
        kotlin.jvm.internal.o.g(mActivity, "mActivity");
        String stringExtra = mActivity.getIntent().getStringExtra("inviteer");
        if (x8.K0(stringExtra)) {
            return;
        }
        String strE = e(e2Var, stringExtra);
        Intent intent = new Intent();
        intent.putExtra("Contact_User", stringExtra);
        intent.putExtra("Contact_RemarkName", strE);
        intent.putExtra("Contact_RoomNickname", strE);
        intent.putExtra("Contact_RoomMember", true);
        intent.putExtra("room_name", str);
        intent.putExtra("Contact_Nick", ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(stringExtra, true).S0());
        intent.putExtra("Contact_Scene", 14);
        intent.putExtra("Is_RoomOwner", true);
        intent.putExtra("Contact_ChatRoomId", str);
        ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.i(intent, mActivity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0163  */
    /* JADX WARN: Type inference failed for: r27v0, types: [di5.l, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.tencent.mm.storage.d3 r24, com.tencent.mm.sdk.coroutines.LifecycleScope r25, di5.a r26, di5.l r27) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.j1.a(com.tencent.mm.storage.d3, com.tencent.mm.sdk.coroutines.LifecycleScope, di5.a, di5.l):void");
    }

    public final CharSequence b(d3 d3Var, v9 v9Var, Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        String str = v9Var != null ? v9Var.field_conDescription : null;
        if (str == null || str.length() == 0) {
            str = d3Var != null ? d3Var.f248410r1 : null;
        }
        if (str == null) {
            str = "";
        }
        StringBuilder sb6 = new StringBuilder("stranger: ");
        sb6.append(v9Var);
        sb6.append(", contact: ");
        sb6.append(d3Var);
        sb6.append(", strangerDesc: ");
        sb6.append(v9Var != null ? v9Var.field_conDescription : null);
        sb6.append(", contactDesc: ");
        sb6.append(d3Var != null ? d3Var.f248410r1 : null);
        m2.j("MicroMsg.ProfileUtilsKt", sb6.toString(), null);
        return str;
    }

    public final Drawable c(d3 d3Var, Activity activity) {
        int size;
        Drawable drawableE;
        kotlin.jvm.internal.o.g(activity, "activity");
        if (d3Var == null || (size = d(d3Var.h1()).size()) <= 0) {
            size = 0;
        }
        if (!(size > 0) || (drawableE = gk.e(activity, R.raw.picture_regular, is4.a.d(activity, R.color.a84))) == null) {
            return null;
        }
        drawableE.setBounds(0, 0, drawableE.getIntrinsicWidth(), drawableE.getIntrinsicHeight());
        return drawableE;
    }

    public final List d(String str) {
        d3 d3VarN;
        LinkedList<t4> linkedList;
        List arrayList = ph5.p0.f327427d;
        if (str == null || (d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(str, true)) == null) {
            return arrayList;
        }
        if (d3VarN.u2()) {
            j50 j50VarJ0 = d3VarN.J0();
            if (j50VarJ0 != null && (linkedList = j50VarJ0.f402101d) != null) {
                arrayList = new ArrayList();
                for (t4 t4Var : linkedList) {
                    pv0.o oVarH = pv0.o.h();
                    String strD = oVarH != null ? oVarH.d(str, t4Var.f410450d) : null;
                    if (strD != null) {
                        arrayList.add(strD);
                    }
                }
            }
        } else {
            ji5.k kVar = new ji5.k(0, 2);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = kVar.iterator();
            while (it.hasNext()) {
                int iB = ((ph5.x0) it).b();
                pv0.o oVarH2 = pv0.o.h();
                String strC = oVarH2 != null ? oVarH2.c(str, iB) : null;
                if (strC != null) {
                    arrayList2.add(strC);
                }
            }
            arrayList = new ArrayList();
            for (Object obj : arrayList2) {
                z7 z7VarA = z7.a((String) obj);
                String str2 = z7VarA.f199965f;
                if (str2 != null) {
                    String strK = e8.k(str2, false, false);
                    if (!str2.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                z2 z2VarO = a3.f199467a.o(z7VarA, null);
                if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayListA = com.tencent.mm.contact.b.a(d3VarN.f248412s1);
            if (arrayListA != null) {
                arrayList = new ArrayList();
                for (Object obj2 : arrayListA) {
                    z7 z7VarA2 = z7.a((String) obj2);
                    String str3 = z7VarA2.f199965f;
                    if (str3 != null) {
                        String strK2 = e8.k(str3, false, false);
                        if (!str3.equals(strK2)) {
                            z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                        }
                    }
                    z2 z2VarO2 = a3.f199467a.o(z7VarA2, null);
                    if (!z2VarO2.a() ? false : z2VarO2.f199952a.B(z2VarO2.f199953b)) {
                        arrayList.add(obj2);
                    }
                }
            }
        }
        m2.j("MicroMsg.ProfileUtilsKt", "getDescImages() username: " + str + ", isContact: " + d3VarN.u2() + ", images: " + arrayList.size(), null);
        return arrayList;
    }

    public final String f(d3 d3Var, Context context, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        String strC1 = "";
        if (d3Var == null) {
            return "";
        }
        if (d3Var.B2()) {
            String string = context.getString(R.string.hnb);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            return string;
        }
        boolean zA2 = d3Var.A2();
        boolean zD1 = ((com.tencent.mm.plugin.sns.storage.m2) cw3.q0.f()).d1(d3Var.h1(), 5L);
        LinkedList linkedList = new LinkedList();
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_set_default_chatonly, 0);
        if (zA2) {
            if (iSa == 0) {
                String string2 = context.getString(d3Var.I == 2 ? R.string.hn5 : R.string.hn7);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                linkedList.add(string2);
            } else {
                String string3 = context.getString(d3Var.I == 2 ? R.string.hn6 : R.string.hn8);
                kotlin.jvm.internal.o.f(string3, "getString(...)");
                linkedList.add(string3);
            }
        }
        if (zD1) {
            if (iSa == 0) {
                String string4 = context.getString(d3Var.I == 2 ? R.string.hn0 : R.string.hn2);
                kotlin.jvm.internal.o.f(string4, "getString(...)");
                linkedList.add(string4);
            } else {
                String string5 = context.getString(d3Var.I == 2 ? R.string.hn1 : R.string.hn3);
                kotlin.jvm.internal.o.f(string5, "getString(...)");
                linkedList.add(string5);
            }
        }
        if (!linkedList.isEmpty()) {
            strC1 = x8.c1(linkedList, context.getResources().getString(R.string.ba0));
            kotlin.jvm.internal.o.d(strC1);
        } else if (!d3.d4(d3Var.h1()) && !z16) {
            strC1 = context.getString(R.string.hmx);
            kotlin.jvm.internal.o.f(strC1, "getString(...)");
        }
        return strC1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0152  */
    /* JADX WARN: Type inference failed for: r28v0, types: [di5.l, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.StringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(com.tencent.mm.storage.d3 r25, com.tencent.mm.sdk.coroutines.LifecycleScope r26, di5.a r27, di5.l r28) {
        /*
            Method dump skipped, instructions count: 612
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.j1.g(com.tencent.mm.storage.d3, com.tencent.mm.sdk.coroutines.LifecycleScope, di5.a, di5.l):void");
    }

    public final List h(d3 contact, Intent intent) {
        String stringExtra;
        String[] strArrB;
        kotlin.jvm.internal.o.g(contact, "contact");
        kotlin.jvm.internal.o.g(intent, "intent");
        List arrayList = (!contact.u2() || (strArrB = com.tencent.mm.contact.a.b(contact)) == null) ? new ArrayList() : ph5.z.x0(strArrB);
        if (intent.getIntExtra("Contact_Scene", 9) != 15 || (stringExtra = intent.getStringExtra("Contact_Search_Mobile")) == null) {
            stringExtra = "";
        }
        if ((!wk5.n0.K(stringExtra)) && !contact.u2()) {
            arrayList.add(stringExtra);
        }
        String stringExtra2 = intent.getStringExtra("contact_phone_number_by_md5");
        if (stringExtra2 == null || stringExtra2.length() == 0) {
            stringExtra2 = f144791a.i(contact, intent);
        }
        String str = stringExtra2 != null ? stringExtra2 : "";
        if (!wk5.n0.K(str)) {
            arrayList.add(str);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!wk5.n0.K((String) obj)) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final String i(d3 contact, Intent intent) {
        kotlin.jvm.internal.o.g(contact, "contact");
        kotlin.jvm.internal.o.g(intent, "intent");
        String strH1 = contact.h1();
        if (strH1 == null) {
            return "";
        }
        long jC = zu4.e.f447591a.c(strH1);
        rz0.a aVarH = null;
        m2.j("MicroMsg.ProfileUtilsKt", "getPhoneByMd5() username: " + strH1 + ", isContact: " + contact.u2() + ", createTime: " + jC, null);
        if (!contact.s2() && contact.u2() && jC < 1737345600) {
            String stringExtra = intent.getStringExtra("Contact_Mobile_MD5");
            String stringExtra2 = intent.getStringExtra("Contact_full_Mobile_MD5");
            if (x8.K0(stringExtra) && x8.K0(stringExtra2)) {
                if (!x8.K0(strH1)) {
                    aVarH = nz0.k.aa().g(strH1);
                    Object[] objArr = new Object[2];
                    objArr[0] = strH1;
                    objArr[1] = aVarH != null ? "false" : "true";
                    m2.j("MicroMsg.ProfileUtilsKt", "Contact name: %s AddrUpload IS NULL? %s", objArr);
                }
            } else if (!x8.K0(stringExtra) || !x8.K0(stringExtra2)) {
                m2.j("MicroMsg.ProfileUtilsKt", "Contact name: %s mMobileByMD5: %s mobileFullMD5:%s", strH1, stringExtra, stringExtra2);
                rz0.b bVarAa = nz0.k.aa();
                rz0.a aVarH2 = bVarAa != null ? bVarAa.h(stringExtra) : null;
                if (aVarH2 == null || x8.K0(aVarH2.e())) {
                    rz0.b bVarAa2 = nz0.k.aa();
                    if (bVarAa2 != null) {
                        aVarH = bVarAa2.h(stringExtra2);
                    }
                } else {
                    aVarH = aVarH2;
                }
                Object[] objArr2 = new Object[2];
                objArr2[0] = strH1;
                objArr2[1] = aVarH != null ? "false" : "true";
                m2.j("MicroMsg.ProfileUtilsKt", "Contact name: %s AddrUpload IS NULL? %s", objArr2);
            }
            if (aVarH != null && !x8.K0(aVarH.e())) {
                String strF = aVarH.f();
                if (strF == null) {
                    strF = "";
                }
                String strR = wk5.i0.r(strF, " ", "", false);
                m2.j("MicroMsg.ProfileUtilsKt", "Contact name: %s mMobileByMD5: %s", strH1, strR);
                return strR;
            }
        }
        return "";
    }
}
