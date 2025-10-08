package md2;

import dz0.w6;
import java.util.Iterator;
import java.util.LinkedList;
import pp2.f5;
import wq4.ht3;
import wq4.rv1;
import wq4.v94;
import wq4.ym2;
import wq4.zm2;

/* loaded from: classes2.dex */
public abstract class o {
    public static final ym2 a(rv1 rv1Var) {
        Object next;
        kotlin.jvm.internal.o.g(rv1Var, "<this>");
        StringBuilder sb6 = new StringBuilder("getFirstCouponInfoInJumpInfo jump_info,size=");
        LinkedList list = rv1Var.getList(11);
        sb6.append(list != null ? Integer.valueOf(list.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNoticeInfoFuncObject", sb6.toString(), null);
        LinkedList list2 = rv1Var.getList(11);
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((ht3) next).getInteger(0) == 10) {
                    break;
                }
            }
            ht3 ht3Var = (ht3) next;
            if (ht3Var != null) {
                try {
                    zm2 zm2Var = new zm2();
                    com.tencent.mm.protobuf.g byteString = ht3Var.getByteString(1);
                    zm2Var.parseFrom(byteString != null ? byteString.g() : null);
                    LinkedList list3 = zm2Var.getList(0);
                    if (list3 != null) {
                        return (ym2) ph5.n0.X(list3);
                    }
                    return null;
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("FinderLiveNoticeInfoFuncObject", "getFirstCouponInfoInJumpInfo " + e16, null);
                }
            }
        }
        return null;
    }

    public static final boolean b(rv1 rv1Var, String username) {
        kotlin.jvm.internal.o.g(rv1Var, "<this>");
        kotlin.jvm.internal.o.g(username, "username");
        if (((w6) ((f5) bv4.n0.c(f5.class))).Ia(username) || rv1Var.getInteger(14) != 1) {
            return false;
        }
        if (((v94) rv1Var.getCustom(19)) != null) {
            v94 v94Var = (v94) rv1Var.getCustom(19);
            if (!(v94Var != null && v94Var.getInteger(0) == 0)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean c(rv1 rv1Var) {
        kotlin.jvm.internal.o.g(rv1Var, "<this>");
        return rv1Var.getInteger(1) == 0;
    }

    public static final void d(rv1 rv1Var, ym2 r16) {
        Object next;
        kotlin.jvm.internal.o.g(rv1Var, "<this>");
        kotlin.jvm.internal.o.g(r16, "r");
        StringBuilder sb6 = new StringBuilder("replaceFirstCouponInfoInJumpInfo jump_info,size=");
        LinkedList list = rv1Var.getList(11);
        sb6.append(list != null ? Integer.valueOf(list.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNoticeInfoFuncObject", sb6.toString(), null);
        LinkedList list2 = rv1Var.getList(11);
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((ht3) next).getInteger(0) == 10) {
                        break;
                    }
                }
            }
            ht3 ht3Var = (ht3) next;
            if (ht3Var != null) {
                try {
                    zm2 zm2Var = new zm2();
                    com.tencent.mm.protobuf.g byteString = ht3Var.getByteString(1);
                    zm2Var.parseFrom(byteString != null ? byteString.g() : null);
                    LinkedList list3 = zm2Var.getList(0);
                    kotlin.jvm.internal.o.f(list3, "getInfo_list(...)");
                    ph5.h0.B(list3);
                    zm2Var.getList(0).addFirst(r16);
                    ht3Var.set(1, j42.b.a(zm2Var));
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("FinderLiveNoticeInfoFuncObject", "replaceFirstCouponInfoInJumpInfo " + e16, null);
                }
            }
        }
    }
}
