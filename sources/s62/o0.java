package s62;

import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.ra;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.flow.g3;
import nt0.kc;
import qb2.c7;
import qb2.nc;
import wq4.gb1;
import wq4.mr1;
import wq4.na4;
import wq4.th1;
import wq4.xa1;
import zd2.d4;
import zd2.o3;
import zd2.p2;
import zd2.p3;
import zd2.q3;
import zd2.r3;
import zd2.s3;
import zd2.t3;
import zd2.u3;
import zd2.v3;
import zd2.w3;

/* loaded from: classes3.dex */
public final class o0 extends r62.s {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
    }

    @Override // r62.s
    public void d(LinkedList msgList) {
        int i16;
        Iterator it;
        LinkedList linkedList;
        int i17;
        xd2.a0 a0Var;
        int i18;
        String headUrl;
        int i19;
        String username;
        String username2;
        List list;
        String str;
        boolean z16;
        xa1 xa1Var;
        boolean z17;
        Object obj;
        FinderContact finderContact;
        String username3;
        FinderContact finderContact2;
        FinderContact finderContact3;
        FinderContact finderContact4;
        FinderContact finderContact5;
        FinderContact finderContact6;
        FinderContact finderContact7;
        FinderContact finderContact8;
        th1 th1Var;
        kotlin.jvm.internal.o.g(msgList, "msgList");
        d4 d4Var = (d4) this.f342852a.a(d4.class);
        LinkedList linkedList2 = new LinkedList();
        ArrayList arrayList = new ArrayList();
        Iterator it5 = msgList.iterator();
        while (true) {
            i16 = 1;
            if (!it5.hasNext()) {
                break;
            }
            Object next = it5.next();
            if (ph5.z.D(d4Var.f443707s1, ((xa1) next).getInteger(1))) {
                arrayList.add(next);
            }
        }
        linkedList2.addAll(arrayList);
        Iterator it6 = linkedList2.iterator();
        while (it6.hasNext()) {
            xa1 xa1Var2 = (xa1) it6.next();
            gb1 gb1Var = new gb1();
            com.tencent.mm.protobuf.g byteString = xa1Var2.getByteString(4);
            byte[] bArrG = byteString != null ? byteString.g() : null;
            if (bArrG != null) {
                try {
                    gb1Var.parseFrom(bArrG);
                } catch (Exception e16) {
                    m2.m("safeParser", "", e16);
                }
            }
            boolean zBooleanValue = ((Boolean) ((g3) d4Var.G).getValue()).booleanValue();
            m2.j("MMFinder.LiveLinkMicSlice", "receive apply mic msg: [sessionId:" + xa1Var2.getString(7) + ", applyUserSdkId:" + gb1Var.getString(10) + " seatPosition: " + gb1Var.getInteger(i16) + "  confirm_expired_time: " + gb1Var.getLong(12) + " autoLink: " + gb1Var.getBoolean(2) + " isPayMic: " + zBooleanValue + ']', null);
            String string = xa1Var2.getString(7);
            if (string != null) {
                HashMap map = d4Var.f443690J;
                if (map.get(string) != null) {
                    m2.j("MMFinder.LiveLinkMicSlice", "has received mic apply, skip msg. sessionId:".concat(string), null);
                } else {
                    long j16 = gb1Var.getLong(12) * 1000;
                    if (j16 <= 0 || kc.c() <= j16) {
                        map.put(string, 0);
                        List list2 = d4Var.f443698o;
                        kotlin.jvm.internal.o.d(list2);
                        ph5.h0.A(list2, new p3(gb1Var));
                        if (gb1Var.getBoolean(4)) {
                            int integer = gb1Var.getInteger(7);
                            String string2 = gb1Var.getString(5);
                            if (string2 == null) {
                                string2 = "";
                            }
                            a0Var = new xd2.a0(integer, string2);
                        } else {
                            a0Var = null;
                        }
                        th1 th1Var2 = (th1) xa1Var2.getCustom(13);
                        if ((th1Var2 != null ? (mr1) th1Var2.getCustom(18) : null) != null || (th1Var = (th1) xa1Var2.getCustom(13)) == null) {
                            it = it6;
                        } else {
                            it = it6;
                            th1Var.set(18, (mr1) gb1Var.getCustom(8));
                        }
                        String string3 = gb1Var.getString(10);
                        th1 th1Var3 = (th1) xa1Var2.getCustom(13);
                        if (th1Var3 == null || (finderContact8 = (FinderContact) th1Var3.getCustom(0)) == null) {
                            i18 = 13;
                            headUrl = null;
                        } else {
                            headUrl = finderContact8.getHeadUrl();
                            i18 = 13;
                        }
                        th1 th1Var4 = (th1) xa1Var2.getCustom(i18);
                        if (th1Var4 == null || (finderContact7 = (FinderContact) th1Var4.getCustom(0)) == null) {
                            i19 = 13;
                            username = null;
                        } else {
                            username = finderContact7.getUsername();
                            i19 = 13;
                        }
                        th1 th1Var5 = (th1) xa1Var2.getCustom(i19);
                        xd2.p pVar = new xd2.p(string3, headUrl, username, (th1Var5 == null || (finderContact6 = (FinderContact) th1Var5.getCustom(0)) == null) ? null : finderContact6.getNickname(), gb1Var.getInteger(0), xa1Var2.getString(7), null, false, ((zd2.v0) d4Var.business(zd2.v0.class)).j5(), null, null, 0, 0, false, null, false, gb1Var.getInteger(11), (th1) xa1Var2.getCustom(13), false, null, null, 0, gb1Var.getInteger(1), null, null, j16, null, 0, 0L, null, null, 2109537984, null);
                        pVar.u(a0Var);
                        list2.add(pVar);
                        List list3 = d4Var.f443702q;
                        kotlin.jvm.internal.o.d(list3);
                        ph5.h0.A(list3, new q3(gb1Var));
                        String string4 = gb1Var.getString(10);
                        th1 th1Var6 = (th1) xa1Var2.getCustom(13);
                        String headUrl2 = (th1Var6 == null || (finderContact5 = (FinderContact) th1Var6.getCustom(0)) == null) ? null : finderContact5.getHeadUrl();
                        th1 th1Var7 = (th1) xa1Var2.getCustom(13);
                        String username4 = (th1Var7 == null || (finderContact4 = (FinderContact) th1Var7.getCustom(0)) == null) ? null : finderContact4.getUsername();
                        th1 th1Var8 = (th1) xa1Var2.getCustom(13);
                        xd2.p pVar2 = new xd2.p(string4, headUrl2, username4, (th1Var8 == null || (finderContact3 = (FinderContact) th1Var8.getCustom(0)) == null) ? null : finderContact3.getNickname(), gb1Var.getInteger(0), xa1Var2.getString(7), null, false, ((zd2.v0) d4Var.business(zd2.v0.class)).j5(), null, null, 0, 0, false, null, false, gb1Var.getInteger(11), (th1) xa1Var2.getCustom(13), false, null, null, 0, gb1Var.getInteger(1), null, null, j16, null, 0, 0L, null, null, 2109537984, null);
                        pVar2.u(a0Var);
                        list3.add(pVar2);
                        if (!zBooleanValue) {
                            w3 w3Var = w3.f444296d;
                            na4 na4Var = d4Var.T;
                            if (ah0.v.y((int) (na4Var != null ? na4Var.f405535d : 0L), 2)) {
                                ph5.h0.A(list2, new r3(w3Var));
                                ph5.h0.A(list3, new s3(w3Var));
                            } else {
                                na4 na4Var2 = d4Var.T;
                                if (ah0.v.y((int) (na4Var2 != null ? na4Var2.f405535d : 0L), 1)) {
                                    ph5.h0.A(list2, new t3(w3Var));
                                    ph5.h0.A(list3, new u3(w3Var));
                                } else {
                                    na4 na4Var3 = d4Var.T;
                                    if (ah0.v.y((int) (na4Var3 != null ? na4Var3.f405535d : 0L), 4)) {
                                        ph5.h0.A(list2, new v3(w3Var));
                                        ph5.h0.A(list3, new o3(w3Var));
                                    }
                                }
                            }
                        }
                        p2 p2Var = (p2) d4Var.business(p2.class);
                        th1 th1Var9 = (th1) xa1Var2.getCustom(13);
                        if (th1Var9 == null || (finderContact2 = (FinderContact) th1Var9.getCustom(0)) == null || (username2 = finderContact2.getUsername()) == null) {
                            username2 = "";
                        }
                        Map map2 = p2Var.A;
                        if (map2.containsKey(username2)) {
                            c7 c7Var = (c7) map2.get(username2);
                            long j17 = c7Var != null ? c7Var.f334236a : 0L;
                            Integer numValueOf = c7Var != null ? Integer.valueOf(c7Var.f334237b) : null;
                            list = list2;
                            str = "MMFinder.LiveLinkMicSlice";
                            long jC = kc.c() - j17;
                            if (j17 <= 0 || kc.c() <= j17) {
                                linkedList = linkedList2;
                                z16 = false;
                            } else {
                                linkedList = linkedList2;
                                z16 = true;
                            }
                            xa1Var = xa1Var2;
                            m2.j("LiveLinkMicLogicSlice", "isCanAutoAccept userName: " + username2 + " pos: " + numValueOf + " curExpiredTime: " + j17 + " offestTime: " + jC + " size: " + map2.size(), null);
                            i17 = 1;
                            z17 = z16 ^ true;
                        } else {
                            linkedList = linkedList2;
                            list = list2;
                            str = "MMFinder.LiveLinkMicSlice";
                            xa1Var = xa1Var2;
                            i17 = 1;
                            z17 = false;
                        }
                        ((f12.d1) ((ra) bv4.n0.c(ra.class))).getClass();
                        if (nc.f334689e) {
                            na4 na4Var4 = d4Var.T;
                            if ((ah0.v.y((int) (na4Var4 != null ? na4Var4.f405535d : 0L), 16) || gb1Var.getBoolean(2) || z17) && !zBooleanValue) {
                                String str2 = str;
                                m2.j(str2, "autoAccept, sessionId:" + string + " mic_sdk_user_id: " + gb1Var.getString(10) + " isPayMic: " + zBooleanValue, null);
                                if (((p2) d4Var.business(p2.class)).C3(false)) {
                                    Iterator it7 = list.iterator();
                                    while (true) {
                                        if (!it7.hasNext()) {
                                            obj = null;
                                            break;
                                        }
                                        Object next2 = it7.next();
                                        if (kotlin.jvm.internal.o.b(((xd2.p) next2).f422719a, gb1Var.getString(10))) {
                                            obj = next2;
                                            break;
                                        }
                                    }
                                    xd2.p pVar3 = (xd2.p) obj;
                                    if (pVar3 != null) {
                                        if (z17) {
                                            p2 p2Var2 = (p2) d4Var.business(p2.class);
                                            th1 th1Var10 = (th1) xa1Var.getCustom(13);
                                            c7 c7Var2 = (c7) p2Var2.A.get((th1Var10 == null || (finderContact = (FinderContact) th1Var10.getCustom(0)) == null || (username3 = finderContact.getUsername()) == null) ? "" : username3);
                                            if (c7Var2 != null) {
                                                pVar3.f422741w = c7Var2.f334237b;
                                            }
                                        }
                                        pVar3.y();
                                        d4Var.z4(pVar3);
                                        ((g3) d4Var.K).i(string);
                                    }
                                } else {
                                    m2.j(str2, "autoAccept fail, over size", null);
                                }
                            }
                        }
                    } else {
                        m2.j("MMFinder.LiveLinkMicSlice", "handleLinkMicMsg current apply has expired, applyExpiredTime: " + j16, null);
                    }
                }
                it = it6;
                linkedList = linkedList2;
                i17 = i16;
            } else {
                it = it6;
                linkedList = linkedList2;
                i17 = i16;
            }
            i16 = i17;
            linkedList2 = linkedList;
            it6 = it;
        }
        m2.j("MMFinder.LiveLinkMicSlice", "handleLinkMicMsg applyMicMsgList:" + linkedList2, null);
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20003};
    }
}
