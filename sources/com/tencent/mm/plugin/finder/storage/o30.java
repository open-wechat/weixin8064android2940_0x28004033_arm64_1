package com.tencent.mm.plugin.finder.storage;

import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.LinkedList;
import wq4.an0;
import wq4.b36;
import wq4.g04;
import wq4.g36;
import wq4.i36;
import wq4.j36;
import wq4.jp3;
import wq4.k14;
import wq4.k36;
import wq4.l36;
import wq4.m36;
import wq4.nv0;
import wq4.oh2;
import wq4.p36;
import wq4.r36;
import wq4.rm0;
import wq4.s61;
import wq4.v04;
import wq4.x26;
import wq4.x36;
import wq4.xp3;
import wq4.y26;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class o30 {
    public o30(kotlin.jvm.internal.i iVar) {
    }

    public static /* synthetic */ FinderItem b(o30 o30Var, FinderObject finderObject, int i16, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            i16 = 0;
        }
        return o30Var.a(finderObject, i16);
    }

    public final FinderItem a(FinderObject feedObject, int i16) {
        String nickname;
        kotlin.jvm.internal.o.g(feedObject, "feedObject");
        FinderItem finderItem = new FinderItem();
        finderItem.setFromType(i16);
        finderItem.setFeedObject(feedObject);
        if (com.tencent.mm.sdk.platformtools.x8.K0(finderItem.getFeedObject().getNickname()) && finderItem.getFeedObject().getContact() != null) {
            FinderContact contact = finderItem.getFeedObject().getContact();
            if (!com.tencent.mm.sdk.platformtools.x8.K0(contact != null ? contact.getNickname() : null)) {
                FinderObject feedObject2 = finderItem.getFeedObject();
                FinderContact contact2 = finderItem.getFeedObject().getContact();
                if (contact2 == null || (nickname = contact2.getNickname()) == null) {
                    nickname = "";
                }
                feedObject2.setNickname(nickname);
            }
        }
        return finderItem;
    }

    public final FinderItem c(FinderObject finderObject, rm0 rm0Var, long j16) {
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        FinderItem finderItem = new FinderItem();
        finderItem.setLocalId(j16);
        finderItem.setFeedObject(finderObject);
        if (rm0Var != null) {
            finderItem.field_localFlag = rm0Var.getInteger(0);
            finderItem.field_postinfo = (v04) rm0Var.getCustom(1);
            finderItem.field_mediaExtList = (k14) rm0Var.getCustom(2);
            finderItem.field_reportObject = (FinderFeedReportObject) rm0Var.getCustom(3);
            finderItem.field_postExtraData = (oh2) rm0Var.getCustom(4);
            finderItem.field_customData = (nv0) rm0Var.getCustom(5);
            finderItem.field_longVideoMediaExtList = (k14) rm0Var.getCustom(6);
            finderItem.field_halfMediaExtList = (k14) rm0Var.getCustom(7);
            finderItem.field_clipList = (g04) rm0Var.getCustom(8);
        }
        return finderItem;
    }

    public final an0 d(FinderObject finderObject) {
        boolean z16;
        boolean z17;
        com.tencent.mm.protobuf.g byteString;
        int i16;
        int i17;
        int i18;
        int i19;
        kotlin.jvm.internal.o.g(finderObject, "<this>");
        x52.nl nlVar = x52.nl.f420402a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) x52.nl.f420437e2).getValue()).p()).intValue();
        int iIntValue2 = ((Number) ((o32.g) ((oh5.n) x52.nl.f420445f2).getValue()).p()).intValue();
        int iIntValue3 = ((Number) ((o32.g) ((oh5.n) x52.nl.f420453g2).getValue()).p()).intValue();
        int iIntValue4 = ((Number) ((o32.g) ((oh5.n) x52.nl.f420461h2).getValue()).p()).intValue();
        int iIntValue5 = ((Number) ((o32.g) ((oh5.n) x52.nl.f420454g3).getValue()).p()).intValue();
        int iIntValue6 = ((Number) ((o32.g) ((oh5.n) x52.nl.f420469i2).getValue()).p()).intValue();
        int iIntValue7 = ((Number) ((o32.g) ((oh5.n) x52.nl.f420477j2).getValue()).p()).intValue();
        int iIntValue8 = ((Number) ((o32.g) ((oh5.n) x52.nl.f420485k2).getValue()).p()).intValue();
        int i26 = 1;
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            z17 = true;
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            z17 = false;
        }
        if (!z17 || (iIntValue == 0 && iIntValue2 == 0 && iIntValue3 == 0 && iIntValue4 == 0 && iIntValue5 == 0 && iIntValue6 == 0 && iIntValue7 == 0 && iIntValue8 == 0)) {
            an0 an0Var = new an0();
            zd2 object_extend = finderObject.getObject_extend();
            byte[] bArrG = (object_extend == null || (byteString = object_extend.getByteString(17)) == null) ? null : byteString.g();
            if (bArrG != null) {
                try {
                    an0Var.parseFrom(bArrG);
                    return an0Var;
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
            return null;
        }
        an0 an0Var2 = new an0();
        if (iIntValue == 1) {
            an0Var2.set(0, 1);
            i36 i36Var = new i36();
            i36Var.set(0, 2);
            i36Var.set(1, Boolean.TRUE);
            i36Var.set(2, 5);
            i36Var.set(3, 5);
            i36Var.set(4, 10);
            i26 = 1;
            an0Var2.set(1, i36Var);
        } else if (iIntValue != 2) {
            if (iIntValue == 3) {
                an0Var2.set(0, 3);
                p36 p36Var = new p36();
                p36Var.set(0, 5);
                p36Var.set(1, 200);
                p36Var.set(2, 10);
                an0Var2.set(3, p36Var);
            } else if (iIntValue == 5) {
                an0Var2.set(0, 5);
                b36 b36Var = new b36();
                b36Var.set(0, 5);
                b36Var.set(1, 5);
                an0Var2.set(5, b36Var);
            } else if (iIntValue == 17) {
                an0Var2.set(0, 17);
                k36 k36Var = new k36();
                LinkedList linkedList = new LinkedList();
                wq4.k70 k70Var = new wq4.k70();
                k70Var.set(0, 1);
                k70Var.set(2, 3000);
                linkedList.add(k70Var);
                wq4.k70 k70Var2 = new wq4.k70();
                k70Var2.set(0, 12);
                k70Var2.set(2, 3000);
                linkedList.add(k70Var2);
                wq4.k70 k70Var3 = new wq4.k70();
                k70Var3.set(0, 19);
                k70Var3.set(2, 3000);
                linkedList.add(k70Var3);
                wq4.k70 k70Var4 = new wq4.k70();
                k70Var4.set(0, 20);
                k70Var4.set(2, 5000);
                linkedList.add(k70Var4);
                k36Var.set(0, linkedList);
                k36Var.set(1, Boolean.FALSE);
                an0Var2.set(9, k36Var);
            }
            i26 = 1;
        } else {
            an0Var2.set(0, 2);
            x36 x36Var = new x36();
            x36Var.set(0, 3);
            i26 = 1;
            x36Var.set(1, 5);
            an0Var2.set(2, x36Var);
        }
        if (iIntValue2 == i26) {
            LinkedList list = an0Var2.getList(12);
            jp3 jp3Var = new jp3();
            jp3Var.set(0, 6);
            l36 l36Var = new l36();
            l36Var.set(0, Boolean.TRUE);
            i16 = 1;
            jp3Var.set(1, l36Var);
            list.add(jp3Var);
        } else {
            i16 = i26;
        }
        if (iIntValue3 == i16) {
            LinkedList list2 = an0Var2.getList(12);
            jp3 jp3Var2 = new jp3();
            jp3Var2.set(0, 7);
            j36 j36Var = new j36();
            j36Var.set(0, 5);
            j36Var.set(2, Boolean.TRUE);
            i16 = 1;
            j36Var.set(1, 2);
            jp3Var2.set(2, j36Var);
            list2.add(jp3Var2);
        }
        if (iIntValue4 == i16) {
            LinkedList list3 = an0Var2.getList(12);
            jp3 jp3Var3 = new jp3();
            jp3Var3.set(0, 8);
            x26 x26Var = new x26();
            x26Var.set(0, new LinkedList(ph5.c0.i(1, 2)));
            jp3Var3.set(3, x26Var);
            list3.add(jp3Var3);
            i17 = 1;
        } else {
            i17 = i16;
        }
        if (iIntValue5 == i17) {
            LinkedList list4 = an0Var2.getList(12);
            jp3 jp3Var4 = new jp3();
            jp3Var4.set(0, 9);
            g36 g36Var = new g36();
            g36Var.set(0, 5);
            g36Var.set(1, 2);
            g36Var.set(2, 3600L);
            jp3Var4.set(4, g36Var);
            list4.add(jp3Var4);
            i17 = 1;
        }
        if (iIntValue6 == i17) {
            LinkedList list5 = an0Var2.getList(12);
            jp3 jp3Var5 = new jp3();
            jp3Var5.set(0, 16);
            m36 m36Var = new m36();
            m36Var.set(0, 5);
            i18 = 1;
            m36Var.set(1, 1);
            m36Var.set(2, 1);
            jp3Var5.set(8, m36Var);
            list5.add(jp3Var5);
        } else {
            i18 = i17;
        }
        if (iIntValue7 == i18) {
            LinkedList list6 = an0Var2.getList(12);
            jp3 jp3Var6 = new jp3();
            jp3Var6.set(0, 18);
            y26 y26Var = new y26();
            y26Var.set(0, 5);
            jp3Var6.set(9, y26Var);
            list6.add(jp3Var6);
            i19 = 1;
        } else {
            i19 = i18;
        }
        if (iIntValue8 == i19) {
            LinkedList list7 = an0Var2.getList(12);
            jp3 jp3Var7 = new jp3();
            jp3Var7.set(0, 20);
            r36 r36Var = new r36();
            r36Var.set(0, 2);
            r36Var.set(1, Boolean.TRUE);
            jp3Var7.set(11, r36Var);
            list7.add(jp3Var7);
        }
        return an0Var2;
    }

    public final boolean e(FinderObject finderObject) {
        xp3 xp3Var;
        String string;
        kotlin.jvm.internal.o.g(finderObject, "<this>");
        zd2 object_extend = finderObject.getObject_extend();
        if (object_extend == null || (xp3Var = (xp3) object_extend.getCustom(41)) == null || (string = xp3Var.getString(4)) == null) {
            return false;
        }
        return string.length() > 0;
    }

    public final boolean f(FinderObject finderObject) {
        boolean z16;
        LinkedList list;
        kotlin.jvm.internal.o.g(finderObject, "<this>");
        x52.nl nlVar = x52.nl.f420402a;
        if (((Number) ((o32.g) ((oh5.n) x52.nl.f420517o2).getValue()).p()).intValue() == 1) {
            z16 = true;
        } else {
            an0 an0VarD = d(finderObject);
            z16 = ah0.v.z(an0VarD != null ? an0VarD.getLong(11) : 0L, 1L);
        }
        an0 an0VarD2 = d(finderObject);
        boolean z17 = (an0VarD2 == null || (list = an0VarD2.getList(12)) == null || !(list.isEmpty() ^ true)) ? false : true;
        an0 an0VarD3 = d(finderObject);
        return (an0VarD3 != null ? an0VarD3.getInteger(0) : 0) > 0 || !z16 || z17;
    }

    public final FinderItem g(s61 s61Var, long j16) {
        kotlin.jvm.internal.o.g(s61Var, "<this>");
        if (((FinderObject) s61Var.getCustom(0)) == null) {
            return new FinderItem();
        }
        FinderObject finderObject = (FinderObject) s61Var.getCustom(0);
        if (finderObject == null) {
            finderObject = new FinderObject();
        }
        return c(finderObject, (rm0) s61Var.getCustom(1), j16);
    }

    public final s61 h(FinderItem finderItem) {
        kotlin.jvm.internal.o.g(finderItem, "<this>");
        s61 s61Var = new s61();
        s61Var.set(0, finderItem.getFeedObject());
        rm0 rm0Var = new rm0();
        rm0Var.set(0, Integer.valueOf(finderItem.field_localFlag));
        rm0Var.set(1, finderItem.field_postinfo);
        rm0Var.set(2, finderItem.field_mediaExtList);
        rm0Var.set(3, finderItem.field_reportObject);
        rm0Var.set(4, finderItem.field_postExtraData);
        rm0Var.set(5, finderItem.field_customData);
        rm0Var.set(6, finderItem.field_longVideoMediaExtList);
        rm0Var.set(7, finderItem.field_halfMediaExtList);
        rm0Var.set(8, finderItem.field_clipList);
        s61Var.set(1, rm0Var);
        return s61Var;
    }
}
