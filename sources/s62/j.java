package s62;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import qb2.nc;
import wq4.fe1;
import wq4.ge1;
import wq4.ih1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class j extends r62.s {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
    }

    @Override // r62.s
    public void d(LinkedList msgList) {
        Object next;
        com.tencent.mm.protobuf.g byteString;
        kotlin.jvm.internal.o.g(msgList, "msgList");
        Iterator it = msgList.iterator();
        while (it.hasNext()) {
            xa1 xa1Var = (xa1) it.next();
            int integer = xa1Var.getInteger(1);
            fe1 fe1Var = null;
            if (integer == 20038) {
                zd2.v0 v0Var = (zd2.v0) nc.f334681a.i(zd2.v0.class);
                if (v0Var != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it5 = msgList.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            break;
                        }
                        Object next2 = it5.next();
                        if (((xa1) next2).getInteger(1) == 20038) {
                            arrayList.add(next2);
                        }
                    }
                    Iterator it6 = arrayList.iterator();
                    if (it6.hasNext()) {
                        next = it6.next();
                        if (it6.hasNext()) {
                            long j16 = ((xa1) next).getLong(12);
                            do {
                                Object next3 = it6.next();
                                long j17 = ((xa1) next3).getLong(12);
                                if (j16 < j17) {
                                    next = next3;
                                    j16 = j17;
                                }
                            } while (it6.hasNext());
                        }
                    } else {
                        next = null;
                    }
                    xa1 xa1Var2 = (xa1) next;
                    if (xa1Var2 != null && (byteString = xa1Var2.getByteString(4)) != null) {
                        StringBuilder sb6 = new StringBuilder("localCheerInfo:");
                        zd2.n0 n0Var = v0Var.f444223t3;
                        sb6.append(n0Var);
                        String string = sb6.toString();
                        String str = v0Var.f444143f;
                        m2.j(str, string, null);
                        if (n0Var.f443951e == 0) {
                            ge1 ge1Var = new ge1();
                            try {
                                ge1Var.parseFrom(byteString.g());
                            } catch (Exception e16) {
                                m2.m("safeParser", "", e16);
                            }
                            m2.j(str, "remoteCheerInfo:" + ah0.b0.g(ge1Var), null);
                            v0Var.O6((ih1) ge1Var.getCustom(0));
                        }
                    }
                }
            } else if (integer == 20075) {
                fe1 fe1Var2 = new fe1();
                com.tencent.mm.protobuf.g byteString2 = xa1Var.getByteString(4);
                byte[] bArrG = byteString2 != null ? byteString2.g() : null;
                if (bArrG != null) {
                    try {
                        fe1Var2.parseFrom(bArrG);
                        fe1Var = fe1Var2;
                    } catch (Exception e17) {
                        m2.m("safeParser", "", e17);
                    }
                }
                ((zd2.l0) this.f342852a.a(zd2.l0.class)).C3(fe1Var);
            }
        }
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20038, 20075};
    }
}
