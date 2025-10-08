package qe2;

import java.util.Iterator;
import java.util.LinkedList;
import wq4.as1;
import wq4.mm1;
import wq4.qr1;
import wq4.tr1;

/* loaded from: classes.dex */
public final class q2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mm1 f336243d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z2 f336244e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(mm1 mm1Var, z2 z2Var) {
        super(0);
        this.f336243d = mm1Var;
        this.f336244e = z2Var;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList list;
        LinkedList<qr1> list2;
        Integer numValueOf;
        LinkedList list3;
        tr1 tr1Var;
        mm1 mm1Var = this.f336243d;
        if (mm1Var != null) {
            tr1 tr1Var2 = (tr1) mm1Var.getCustom(1);
            String string = tr1Var2 != null ? tr1Var2.getString(0) : null;
            z2 z2Var = this.f336244e;
            mm1 mm1Var2 = z2Var.f336341o;
            String string2 = (mm1Var2 == null || (tr1Var = (tr1) mm1Var2.getCustom(1)) == null) ? null : tr1Var.getString(0);
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLotterySlice", "mergeLotteryRecord localRecordLotteryId:" + string2 + ",remoteRecordId:" + string, null);
            if (!(string == null || string.length() == 0)) {
                if ((string2 == null || string2.length() == 0) || !kotlin.jvm.internal.o.b(string2, string)) {
                    z2Var.S3(mm1Var);
                } else {
                    mm1 mm1Var3 = z2Var.f336341o;
                    if (mm1Var3 != null) {
                        mm1Var3.set(1, (tr1) mm1Var.getCustom(1));
                        mm1Var3.set(2, mm1Var.getByteString(2));
                        mm1Var3.set(3, Integer.valueOf(mm1Var.getInteger(3)));
                        mm1Var3.set(9, mm1Var.getString(9));
                        LinkedList linkedList = new LinkedList();
                        as1 as1Var = (as1) mm1Var.getCustom(4);
                        if (as1Var != null && (list2 = as1Var.getList(0)) != null) {
                            for (qr1 qr1Var : list2) {
                                as1 as1Var2 = (as1) mm1Var3.getCustom(4);
                                if (as1Var2 == null || (list3 = as1Var2.getList(0)) == null) {
                                    numValueOf = null;
                                } else {
                                    Iterator it = list3.iterator();
                                    int i16 = 0;
                                    while (true) {
                                        if (!it.hasNext()) {
                                            i16 = -1;
                                            break;
                                        }
                                        if (kotlin.jvm.internal.o.b(((qr1) it.next()).getString(0), qr1Var.getString(0))) {
                                            break;
                                        }
                                        i16++;
                                    }
                                    numValueOf = Integer.valueOf(i16);
                                }
                                if (numValueOf != null && numValueOf.intValue() == -1) {
                                    linkedList.add(qr1Var);
                                }
                            }
                        }
                        as1 as1Var3 = (as1) mm1Var3.getCustom(4);
                        if (as1Var3 != null && (list = as1Var3.getList(0)) != null) {
                            list.addAll(linkedList);
                        }
                    }
                    StringBuilder sb6 = new StringBuilder("after mergeLotteryRecord lotteryRecord:");
                    Object obj = z2Var.f336341o;
                    if (obj == null) {
                        obj = "";
                    }
                    sb6.append(ah0.b0.g(obj));
                    com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLotterySlice", sb6.toString(), null);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
