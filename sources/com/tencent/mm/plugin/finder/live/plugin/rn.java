package com.tencent.mm.plugin.finder.live.plugin;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.jw1;
import wq4.m02;
import wq4.mo1;
import wq4.pg5;
import wq4.tf1;
import wq4.th1;
import wq4.vo1;
import wq4.wc1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class rn {
    public rn(kotlin.jvm.internal.i iVar) {
    }

    public final void a(String str, int i16, String str2, int i17, boolean z16, pn localGiftMsgParams, List list) {
        Object[] objArr;
        int integer;
        String str3;
        LinkedList linkedList;
        kotlin.jvm.internal.o.g(localGiftMsgParams, "localGiftMsgParams");
        String str4 = "Finder.FinderLiveGiftSendPlugin";
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftSendPlugin", "addLocalGiftMsg giftId: " + str + " diffCnt: " + i17 + " isFromPatchSend: " + z16 + " comboId: " + str2, null);
        if (list == null || !(!list.isEmpty())) {
            objArr = null;
        } else {
            objArr = null;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftSendPlugin", "addLocalGiftMsg random gift, animation id:".concat(ph5.n0.e0(list, null, null, null, 0, null, qn.f108004d, 31, null)), null);
        }
        qb2.w6 w6Var = qb2.w6.f335063a;
        z52.h hVarE = w6Var.e(str);
        boolean zG = w6Var.g(hVarE);
        if (hVarE == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftSendPlugin", "addLocalGiftMsg giftInfo is null,giftId:" + str + ",cnt:" + i16 + ",comboId:" + str2 + ",diffCnt:" + i17, objArr);
            return;
        }
        xa1 xa1Var = new xa1();
        wc1 wc1Var = new wc1();
        wc1Var.set(0, hVarE.field_rewardProductId);
        wc1Var.set(3, hVarE.e1());
        pg5 pg5Var = new pg5();
        m02 m02Var = localGiftMsgParams.f107874c;
        pg5Var.set(0, com.tencent.mm.protobuf.g.b(m02Var.toByteArray()));
        pg5Var.set(1, 0);
        wc1Var.set(8, pg5Var);
        int i18 = 11;
        if (hVarE.c1()) {
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    vo1 vo1Var = ((wk0) it.next()).f108895a;
                    if (vo1Var != null) {
                        arrayList.add(vo1Var);
                    }
                }
            }
            wc1Var.getList(9).addAll(arrayList);
        } else if (hVarE.Z0()) {
            ArrayList arrayList2 = new ArrayList();
            if (list != null) {
                Iterator it5 = list.iterator();
                while (it5.hasNext()) {
                    mo1 mo1Var = ((wk0) it5.next()).f108896b;
                    if (mo1Var != null) {
                        arrayList2.add(mo1Var);
                    }
                }
            }
            wc1Var.getList(11).addAll(arrayList2);
        } else {
            zd2.f2 f2Var = (zd2.f2) qb2.nc.f334681a.i(zd2.f2.class);
            if (f2Var != null && f2Var.f443769i) {
                if (list != null) {
                    Iterator it6 = list.iterator();
                    integer = 0;
                    while (it6.hasNext()) {
                        jw1 jw1Var = ((wk0) it6.next()).f108897c;
                        integer += jw1Var != null ? jw1Var.getInteger(1) : 0;
                    }
                } else {
                    integer = 0;
                }
                wc1Var.set(12, Integer.valueOf(integer));
            }
        }
        wc1Var.set(10, Integer.valueOf(localGiftMsgParams.f107875d));
        xa1Var.set(4, com.tencent.mm.protobuf.g.b(wc1Var.toByteArray()));
        th1 th1Var = new th1();
        tb2.e eVar = localGiftMsgParams.f107872a;
        LinkedList linkedList2 = ((zd2.v0) eVar.a(zd2.v0.class)).f444155h;
        if (linkedList2 != null) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it7 = linkedList2.iterator();
            while (it7.hasNext()) {
                Object next = it7.next();
                Iterator it8 = it7;
                String str5 = str4;
                if (((tf1) next).getInteger(0) != 4) {
                    arrayList3.add(next);
                }
                it7 = it8;
                str4 = str5;
            }
            str3 = str4;
            linkedList = new LinkedList(arrayList3);
            i18 = 11;
        } else {
            str3 = "Finder.FinderLiveGiftSendPlugin";
            linkedList = null;
        }
        th1Var.set(i18, linkedList);
        md2.k4 k4Var = md2.k4.f304092a;
        th1Var.set(0, k4Var.o0(eVar));
        th1Var.set(7, Integer.valueOf(k4Var.h0()));
        xa1Var.set(13, th1Var);
        xa1Var.set(1, 20009);
        ld2.g1 g1Var = new ld2.g1(xa1Var);
        g1Var.f297633h = str2;
        if (z16) {
            g1Var.f297634i = 0;
            g1Var.f297635m = i16;
        } else {
            g1Var.f297634i = i16;
            g1Var.f297635m = 1;
        }
        g1Var.f297630e = g1Var.f297634i > 1 ? zG ? ld2.h1.f297663d : ld2.h1.f297665f : zG ? ld2.h1.f297664e : ld2.h1.f297666g;
        String str6 = localGiftMsgParams.f107873b;
        if (str6.length() == 0) {
            str6 = ((zd2.v0) eVar.a(zd2.v0.class)).f444185n;
        }
        kotlin.jvm.internal.o.g(str6, "<set-?>");
        g1Var.f297641s = str6;
        g1Var.f297644v = m02Var.getInteger(0) == 9;
        com.tencent.mm.sdk.platformtools.m2.j(str3, "addLocalGiftMsg local add GiftShowInfo:" + g1Var + ",diffCnt:" + i17, null);
        ((ld2.e1) ((zd2.v0) eVar.a(zd2.v0.class)).f444149g).g(g1Var);
    }
}
