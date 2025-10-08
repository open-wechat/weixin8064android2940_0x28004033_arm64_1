package com.tencent.mm.plugin.finder.extension.reddot;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.a30;
import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import nt0.kc;
import wq4.hu2;
import wq4.kr2;
import wq4.lk2;

/* loaded from: classes9.dex */
public final class b1 implements pp2.z7 {

    /* renamed from: e */
    public static final List f99597e = ph5.c0.i("finder_wx_private_msg_entrance", "FinderWXMessageConversation", "finder_private_msg_entrance", "FinderMessageConversation", "AuthorProfileNotify", "FinderMessageEntryRight", "NotificationCenterLike", "NotificationCenterComment", "NotificationCenterFollow", "WxMessageEntry", "WxMessageEntryRight", "WxMessageComment", "WxMessageLike", "AuthorProfileMemberNotify", "MemberNotificationCenterLike", "MemberNotificationCenterJoin", "MemberNotificationCenterComment", "TLPersonalCenter", "FinderMentionEntrance", "Discovery", "FinderSwitchAccount");

    /* renamed from: f */
    public static final List f99598f = ph5.c0.i("finder_private_msg_entrance", "FinderMessageConversation", "AuthorProfileNotify", "NotificationCenterLike", "NotificationCenterComment", "NotificationCenterFollow", "AuthorProfileMemberNotify", "MemberNotificationCenterLike", "MemberNotificationCenterJoin", "MemberNotificationCenterComment", "FinderMessageEntryRight");

    /* renamed from: a */
    public final pp2.z8 f99599a;

    /* renamed from: b */
    public final com.tencent.mm.sdk.platformtools.q3 f99600b;

    /* renamed from: c */
    public boolean f99601c;

    /* renamed from: d */
    public final x f99602d;

    public b1(pp2.z8 redDotManager) {
        kotlin.jvm.internal.o.g(redDotManager, "redDotManager");
        this.f99599a = redDotManager;
        this.f99600b = new com.tencent.mm.sdk.platformtools.q3("FinderMsgRedDotCountHandler");
        this.f99602d = new x();
    }

    public static /* synthetic */ void p(b1 b1Var, String str, ArrayList arrayList, HashSet hashSet, pp2.y7 y7Var, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            arrayList = new ArrayList();
        }
        if ((i16 & 4) != 0) {
            hashSet = new HashSet();
        }
        b1Var.o(str, arrayList, hashSet, y7Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:350:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0355  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.lang.String r25, java.lang.String r26, java.util.ArrayList r27, pp2.y7 r28, boolean r29) {
        /*
            Method dump skipped, instructions count: 878
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.b1.a(java.lang.String, java.lang.String, java.util.ArrayList, pp2.y7, boolean):void");
    }

    public final void b(String str, String str2, ArrayList arrayList, pp2.y7 y7Var) throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis();
        a30 a30VarJc = ((dz0.w6) bv4.n0.c(dz0.w6.class)).Jc();
        int iS0 = a30VarJc.S0(2, 2, str2);
        boolean z16 = true;
        int iS02 = a30VarJc.S0(2, 1, str2);
        Object obj = null;
        q12.b bVarT = k12.a.T(k12.b.f285577e, str2, false, 2, null);
        int i16 = bVarT != null ? bVarT.field_systemMsgCount : 0;
        boolean z17 = rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_FINDER_LATEST_NOTIFICATION_SYS_MSG_END_TIME_LONG_SYNC, 0L) * 1000 < kc.c();
        String strV = "";
        if (z17) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LATEST_NOTIFICATION_SYS_MSG_CONTENT_STRING_SYNC, "");
        } else {
            strV = rg0.j1.u().d().v(com.tencent.mm.storage.y2.USERINFO_FINDER_LATEST_NOTIFICATION_SYS_MSG_CONTENT_STRING_SYNC, "");
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "[calFinderPrivateMsg] Cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms \u89c6\u9891\u53f7\u8eab\u4efd\u79c1\u4fe1=" + iS0 + " \u89c6\u9891\u53f7\u56e2\u961f=" + i16 + " \u6253\u62db\u547c\u6d88\u606f=" + iS02 + " \u900f\u51fa\u6587\u6848=" + strV + " \u7ed3\u675f=" + z17, null);
        int i17 = iS0 + i16;
        if (i17 > 0) {
            ph5.h0.A(arrayList, f0.f99688d);
            kr2 kr2Var = new kr2();
            kr2Var.f403391z = str2;
            kr2Var.f403377i = "finder_private_msg_entrance";
            kr2Var.f403378m = "TLPersonalCenter";
            kr2Var.f403376h = 2;
            kr2Var.f403372d = 2;
            kr2Var.f403373e = i17;
            if (!(strV == null || strV.length() == 0)) {
                kr2Var.f403374f = strV;
            }
            arrayList.add(kr2Var);
            ph5.h0.A(arrayList, g0.f99728d);
            kr2 kr2Var2 = new kr2();
            kr2Var2.f403391z = str2;
            kr2Var2.f403377i = "FinderMessageConversation";
            kr2Var2.f403378m = "finder_private_msg_entrance";
            kr2Var2.f403376h = 1;
            kr2Var2.f403372d = 1;
            arrayList.add(kr2Var2);
            return;
        }
        if (iS02 <= 0 || !(y7Var == pp2.y7.B || y7Var == pp2.y7.f329640v)) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                kr2 kr2Var3 = (kr2) next;
                if (kotlin.jvm.internal.o.b(kr2Var3.f403377i, "finder_private_msg_entrance") && kr2Var3.f403372d == 1) {
                    obj = next;
                    break;
                }
            }
            if (obj == null) {
                ph5.h0.A(arrayList, j0.f99805d);
                ph5.h0.A(arrayList, e0.f99663d);
                return;
            }
            return;
        }
        ph5.h0.A(arrayList, h0.f99746d);
        ph5.h0.A(arrayList, i0.f99783d);
        kr2 kr2Var4 = new kr2();
        kr2Var4.f403391z = str2;
        kr2Var4.f403377i = "finder_private_msg_entrance";
        kr2Var4.f403378m = "TLPersonalCenter";
        kr2Var4.f403376h = 2;
        kr2Var4.f403372d = 1;
        if (strV != null && strV.length() != 0) {
            z16 = false;
        }
        if (!z16) {
            kr2Var4.f403374f = strV;
        }
        arrayList.add(kr2Var4);
    }

    public final void c(String str, ArrayList arrayList, pp2.y7 y7Var) throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis();
        a30 a30VarJc = ((dz0.w6) bv4.n0.c(dz0.w6.class)).Jc();
        int iS0 = a30VarJc.S0(1, 2, "");
        int iS02 = a30VarJc.S0(1, 1, "");
        int iS03 = a30VarJc.S0(1, 3, "");
        int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_PRIVATE_SYS_MSG_UNREAD_COUNT_INT_SYNC, 0);
        pp2.y7 y7Var2 = pp2.y7.f329640v;
        Object obj = null;
        if (y7Var != y7Var2) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "[calWxPrivateMsg] Cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms \u5fae\u4fe1\u8eab\u4efd\u79c1\u4fe1=" + iS0 + " \u9a6c\u7532\u8eab\u4efd\u79c1\u4fe1=" + iS03 + " \u6253\u62db\u547c\u6d88\u606f=" + iS02 + " \u5fae\u4fe1\u7cfb\u7edf\u6d88\u606f=" + iR, null);
        }
        int i16 = iS0 + iS03 + iR;
        if (i16 > 0) {
            ph5.h0.A(arrayList, r0.f100019d);
            kr2 kr2Var = new kr2();
            kr2Var.f403377i = "finder_wx_private_msg_entrance";
            kr2Var.f403378m = "TLPersonalCenter";
            kr2Var.f403376h = 2;
            kr2Var.f403372d = 2;
            kr2Var.f403373e = i16;
            arrayList.add(kr2Var);
            ph5.h0.A(arrayList, s0.f100101d);
            kr2 kr2Var2 = new kr2();
            kr2Var2.f403377i = "FinderWXMessageConversation";
            kr2Var2.f403378m = "finder_wx_private_msg_entrance";
            kr2Var2.f403376h = 1;
            kr2Var2.f403372d = 1;
            arrayList.add(kr2Var2);
            return;
        }
        if (iS02 > 0 && (y7Var == pp2.y7.A || y7Var == y7Var2)) {
            ph5.h0.A(arrayList, t0.f100130d);
            ph5.h0.A(arrayList, u0.f100144d);
            kr2 kr2Var3 = new kr2();
            kr2Var3.f403377i = "finder_wx_private_msg_entrance";
            kr2Var3.f403378m = "TLPersonalCenter";
            kr2Var3.f403376h = 2;
            kr2Var3.f403372d = 1;
            arrayList.add(kr2Var3);
            return;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            kr2 kr2Var4 = (kr2) next;
            if (kotlin.jvm.internal.o.b(kr2Var4.f403377i, "finder_wx_private_msg_entrance") && kr2Var4.f403372d == 1) {
                obj = next;
                break;
            }
        }
        if (obj == null) {
            ph5.h0.A(arrayList, v0.f100169d);
            ph5.h0.A(arrayList, q0.f99993d);
        }
    }

    public void d(String finderUsername, pp2.y7 source) {
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        kotlin.jvm.internal.o.g(source, "source");
        HashMap map = new HashMap();
        List<String> list = f99598f;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            for (ra raVar : pp2.z8.O0(this.f99599a, (String) it.next(), finderUsername, false, false, 12, null)) {
                String str = raVar.field_tips_uuid;
                if (str == null || str.length() == 0) {
                    com.tencent.mm.sdk.platformtools.m2.e(f(finderUsername, source), "tips_uuid is null! " + raVar, null);
                }
                String str2 = raVar.field_tips_uuid;
                if (str2 == null) {
                    str2 = raVar.field_tipsId;
                }
                kotlin.jvm.internal.o.d(str2);
                map.put(str2, raVar);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(f(finderUsername, source), "[clearMessageRedDot] finderUsername=" + finderUsername + " deleteCtrlInfoSet=" + map, null);
        for (Map.Entry entry : map.entrySet()) {
            for (String str3 : list) {
                kr2 kr2VarP0 = ((ra) entry.getValue()).P0(str3);
                this.f99599a.g0((ra) entry.getValue(), str3, true, kr2VarP0 != null ? kr2VarP0.f403391z : null);
            }
        }
        h(finderUsername, source);
    }

    public final void e(String str, String str2, ArrayList arrayList, HashSet hashSet, boolean z16) {
        if (z16) {
            StringBuilder sb6 = new StringBuilder("[fillShowInfoList#berfore] ");
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                kr2 kr2Var = (kr2) it.next();
                arrayList2.add(kr2Var.f403377i + '#' + kr2Var.f403372d + '#' + kr2Var.f403373e);
            }
            sb6.append(arrayList2);
            sb6.append(" ignoreReadPathSet=");
            sb6.append(hashSet);
            com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        }
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            String str3 = ((kr2) it5.next()).f403377i;
            if (str3 == null) {
                str3 = "";
            }
            arrayList3.add(str3);
        }
        hashSet.addAll(arrayList3);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : f99597e) {
            if (true ^ hashSet.contains((String) obj)) {
                arrayList4.add(obj);
            }
        }
        Iterator it6 = arrayList4.iterator();
        while (it6.hasNext()) {
            kr2 kr2VarB0 = this.f99599a.b0((String) it6.next(), str2);
            if (kr2VarB0 != null) {
                if (!(kr2VarB0.f403372d == 1 && kotlin.jvm.internal.o.b(kr2VarB0.f403377i, "Discovery"))) {
                    arrayList.add(kr2VarB0);
                }
            }
        }
        if (z16) {
            StringBuilder sb7 = new StringBuilder("[fillShowInfoList#after] ");
            ArrayList arrayList5 = new ArrayList(ph5.d0.q(arrayList, 10));
            Iterator it7 = arrayList.iterator();
            while (it7.hasNext()) {
                kr2 kr2Var2 = (kr2) it7.next();
                arrayList5.add(kr2Var2.f403377i + '#' + kr2Var2.f403372d + '#' + kr2Var2.f403373e);
            }
            sb7.append(arrayList5);
            com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
        }
    }

    public final String f(String str, pp2.y7 y7Var) {
        if (str == null || str.length() == 0) {
            return "Finder.MsgRedDot#@null#" + y7Var;
        }
        StringBuilder sb6 = new StringBuilder("Finder.MsgRedDot#");
        q12.b bVarT = k12.a.T(k12.b.f285577e, str, false, 2, null);
        String str2 = bVarT != null ? bVarT.field_nickname : null;
        if (str2 == null) {
            str2 = "@null";
        }
        sb6.append(str2);
        sb6.append('#');
        sb6.append(y7Var);
        return sb6.toString();
    }

    public final String g(List list) {
        ArrayList<kr2> arrayList = new ArrayList(list);
        ph5.h0.A(arrayList, new y0(ph5.c0.i("finder_wx_private_msg_entrance", "finder_private_msg_entrance", "AuthorProfileMemberNotify", "AuthorProfileNotify", "WxMessageEntry")));
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        for (kr2 kr2Var : arrayList) {
            arrayList2.add(kr2Var.f403377i + '#' + kr2Var.f403372d + '#' + kr2Var.f403373e);
        }
        return arrayList2.toString();
    }

    public void h(String str, pp2.y7 source) {
        kotlin.jvm.internal.o.g(source, "source");
        p(this, str, null, null, source, 6, null);
    }

    public final void i(int i16, int i17, int i18, String finderUsername) {
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        pp2.y7 y7Var = pp2.y7.f329641w;
        String strF = f(finderUsername, y7Var);
        if (i16 <= 0 && i17 <= 0 && i18 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j(strF, "[notifyFinderMsgCount] server error.", null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i19 = i16 + i17 + i18;
        kr2 kr2Var = new kr2();
        kr2Var.f403373e = i19;
        kr2Var.f403372d = i19 > 0 ? 2 : 1;
        kr2Var.f403376h = 1;
        kr2Var.f403377i = "AuthorProfileMemberNotify";
        kr2Var.f403391z = finderUsername;
        arrayList.add(kr2Var);
        com.tencent.mm.sdk.platformtools.m2.j(strF, "isEnableLike :true isEnableComment:true isEnableFollow:true messageCount:" + i19, null);
        if (i16 > 0) {
            kr2 kr2Var2 = new kr2();
            kr2Var2.f403372d = 2;
            kr2Var2.f403376h = 1;
            kr2Var2.f403377i = "MemberNotificationCenterLike";
            kr2Var2.f403373e = i16;
            kr2Var2.f403391z = finderUsername;
            arrayList.add(kr2Var2);
        }
        if (i17 > 0) {
            kr2 kr2Var3 = new kr2();
            kr2Var3.f403372d = 2;
            kr2Var3.f403376h = 1;
            kr2Var3.f403377i = "MemberNotificationCenterComment";
            kr2Var3.f403373e = i17;
            kr2Var3.f403391z = finderUsername;
            arrayList.add(kr2Var3);
        }
        if (i18 > 0) {
            kr2 kr2Var4 = new kr2();
            kr2Var4.f403372d = 2;
            kr2Var4.f403376h = 1;
            kr2Var4.f403377i = "MemberNotificationCenterJoin";
            kr2Var4.f403373e = i18;
            kr2Var4.f403391z = finderUsername;
            arrayList.add(kr2Var4);
        }
        o(finderUsername, arrayList, ph5.p1.b("AuthorProfileMemberNotify", "MemberNotificationCenterLike", "MemberNotificationCenterJoin", "MemberNotificationCenterComment"), y7Var);
    }

    public final void j(int i16, int i17, int i18, int i19, String finderUsername) {
        int i26;
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        if (finderUsername.length() == 0) {
            ah0.z.a(np2.b.f313277b, "notifyFinderMentionCount", false, null, "changelcai", false, false, null, 116, null);
            return;
        }
        if (i19 > 0) {
            k12.b bVar = k12.b.f285577e;
            q12.c cVar = new q12.c(finderUsername);
            cVar.field_systemMsgCount = i19;
            bVar.P2(cVar, q12.j.A);
        }
        pp2.y7 y7Var = pp2.y7.f329642x;
        String strF = f(finderUsername, y7Var);
        if (i16 <= 0 && i17 <= 0 && i18 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j(strF, "[notifyFinderMsgCount] only update systemCount=" + i19 + '.', null);
            return;
        }
        this.f99602d.f100198a = false;
        ArrayList arrayList = new ArrayList();
        b32.s1 s1VarB = b32.h.f11556a.b(finderUsername);
        long j16 = s1VarB != null ? s1VarB.field_messageStatus : 0L;
        boolean z16 = (j16 & 1) != 1;
        boolean z17 = (j16 & 2) != 2;
        boolean z18 = (j16 & 4) != 4;
        int i27 = z16 ? i16 : 0;
        int i28 = z17 ? i17 : 0;
        int i29 = z18 ? i18 : 0;
        int i36 = i27 + i28 + i29;
        if (i36 != i16 + i17 + i18) {
            com.tencent.mm.sdk.platformtools.m2.j(strF, "[notifyFinderMsgCount] server error? [" + i16 + ':' + i17 + ':' + i18 + "] => [" + i27 + ':' + i28 + ':' + i29 + "]finderUsername=" + finderUsername, null);
        }
        if (i16 > 0) {
            kr2 kr2Var = new kr2();
            kr2Var.f403372d = i27 > 0 ? 2 : 1;
            kr2Var.f403376h = 1;
            kr2Var.f403377i = "NotificationCenterLike";
            kr2Var.f403373e = i16;
            kr2Var.f403391z = finderUsername;
            arrayList.add(kr2Var);
        }
        if (i17 > 0) {
            kr2 kr2Var2 = new kr2();
            kr2Var2.f403372d = i28 > 0 ? 2 : 1;
            kr2Var2.f403376h = 1;
            kr2Var2.f403377i = "NotificationCenterComment";
            kr2Var2.f403373e = i17;
            kr2Var2.f403391z = finderUsername;
            arrayList.add(kr2Var2);
        }
        if (i18 > 0) {
            kr2 kr2Var3 = new kr2();
            kr2Var3.f403372d = i29 > 0 ? 2 : 1;
            i26 = 1;
            kr2Var3.f403376h = 1;
            kr2Var3.f403377i = "NotificationCenterFollow";
            kr2Var3.f403373e = i18;
            kr2Var3.f403391z = finderUsername;
            arrayList.add(kr2Var3);
        } else {
            i26 = 1;
        }
        kr2 kr2Var4 = new kr2();
        kr2Var4.f403391z = finderUsername;
        kr2Var4.f403377i = "AuthorProfileNotify";
        kr2Var4.f403378m = "TLPersonalCenter";
        kr2Var4.f403376h = 2;
        kr2Var4.f403372d = i36 <= 0 ? i26 : 2;
        if (i36 <= 0) {
            i36 = 0;
        }
        kr2Var4.f403373e = i36;
        arrayList.add(kr2Var4);
        o(finderUsername, arrayList, ph5.p1.b("AuthorProfileNotify", "NotificationCenterFollow", "NotificationCenterComment", "NotificationCenterLike"), y7Var);
    }

    public final void k(lk2 ctrlInfo) {
        kotlin.jvm.internal.o.g(ctrlInfo, "ctrlInfo");
        o(ctrlInfo.f404144q, new ArrayList(ctrlInfo.f404137g), ph5.p1.b(""), pp2.y7.f329643y);
    }

    public final void l(hu2 mention) {
        LinkedList linkedList;
        kotlin.jvm.internal.o.g(mention, "mention");
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_IS_BUBBLE_BOOLEAN_SYNC, Boolean.FALSE);
        lk2 lk2Var = (lk2) mention.getCustom(5);
        ArrayList arrayList = (lk2Var == null || (linkedList = lk2Var.f404137g) == null) ? new ArrayList() : new ArrayList(linkedList);
        HashSet hashSetB = ph5.p1.b("WxMessageEntry", "WxMessageComment", "WxMessageLike");
        this.f99602d.f100199b = false;
        o(null, arrayList, hashSetB, pp2.y7.f329644z);
    }

    public void m() {
        Iterator it = k12.a.J0(k12.b.f285577e, false, 1, null).iterator();
        while (it.hasNext()) {
            p(this, ((q12.b) it.next()).field_username, null, null, pp2.y7.f329627f, 6, null);
        }
    }

    public final void n() {
        pp2.y7 y7Var = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_MSG_RED_DOT_VERSION_INT_SYNC, 0) < 1 ? pp2.y7.f329640v : pp2.y7.f329628g;
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.f119169p5).getValue()).p()).intValue() == 1) {
            q(f("", y7Var), y7Var, "");
        }
        Iterator it = k12.a.J0(k12.b.f285577e, false, 1, null).iterator();
        while (it.hasNext()) {
            String str = ((q12.b) it.next()).field_username;
            String strF = f(str, y7Var);
            kotlin.jvm.internal.o.d(str);
            q(strF, y7Var, str);
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_MSG_RED_DOT_VERSION_INT_SYNC, 1);
    }

    public final void o(String str, ArrayList arrayList, HashSet hashSet, pp2.y7 y7Var) {
        if (((f2) this.f99599a).Y0()) {
            this.f99600b.post(new z0(this, str, y7Var, arrayList, hashSet));
        } else {
            com.tencent.mm.sdk.platformtools.m2.e(f(str, y7Var), "postBuildRedDot but accountNotReady!", null);
        }
    }

    public final void q(String str, pp2.y7 y7Var, String str2) throws Throwable {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet(f99597e);
        ph5.h0.z(hashSet, new a1(ph5.c0.i("AuthorProfileNotify", "NotificationCenterLike", "NotificationCenterComment", "NotificationCenterFollow", "AuthorProfileMemberNotify", "MemberNotificationCenterLike", "MemberNotificationCenterJoin", "MemberNotificationCenterComment", "WxMessageEntry", "WxMessageComment", "WxMessageLike")));
        if (y7Var == pp2.y7.f329640v) {
            c(str, arrayList, y7Var);
            b(str, str2, arrayList, y7Var);
        }
        e(str, str2, arrayList, hashSet, false);
        HashSet hashSet2 = new HashSet();
        List listI = ph5.c0.i(2, 1, 1006, 1007, 1008, Integer.valueOf(TXLiveConstants.PUSH_EVT_ROOM_NEED_REENTER), Integer.valueOf(TXLiveConstants.PUSH_EVT_ROOM_IN_FAILED), 29, 1024);
        Iterator it = listI.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            pp2.z8 z8Var = this.f99599a;
            Set setY = z8Var.Y();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : setY) {
                if (listI.contains(Integer.valueOf(((ra) obj).field_ctrType))) {
                    arrayList2.add(obj);
                }
            }
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                z8Var.g(iIntValue, str2, new w0(iIntValue, hashSet2));
            }
        }
        HashSet hashSet3 = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        Iterator it6 = hashSet2.iterator();
        while (it6.hasNext()) {
            Object next = it6.next();
            if (hashSet3.add(((ra) next).field_tipsId)) {
                arrayList3.add(next);
            }
        }
        Iterator it7 = arrayList3.iterator();
        while (it7.hasNext()) {
            ra raVar = (ra) it7.next();
            StringBuilder sb6 = new StringBuilder("[clearOtherMsgCtrlInfo] clear this ");
            sb6.append(raVar.field_tipsId);
            sb6.append(" type=");
            sb6.append(raVar.field_ctrInfo.f404135e);
            sb6.append("showInfo=");
            LinkedList<kr2> show_infos = raVar.field_ctrInfo.f404137g;
            kotlin.jvm.internal.o.f(show_infos, "show_infos");
            ArrayList arrayList4 = new ArrayList(ph5.d0.q(show_infos, 10));
            for (kr2 kr2Var : show_infos) {
                arrayList4.add(kr2Var.f403377i + '#' + kr2Var.f403372d + '#' + kr2Var.f403373e);
            }
            sb6.append(arrayList4);
            sb6.append(' ');
            sb6.append(str2);
            com.tencent.mm.sdk.platformtools.m2.s(str, sb6.toString(), null);
        }
        p(this, str2, arrayList, null, y7Var, 4, null);
    }
}
