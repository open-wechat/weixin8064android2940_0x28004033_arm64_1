package s62;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import qb2.nc;
import wq4.kw1;
import wq4.rx3;
import wq4.xa1;
import wq4.z60;
import y62.j7;
import y62.r7;
import y62.y5;

/* loaded from: classes3.dex */
public final class y extends r62.s {

    /* renamed from: c */
    public final String f352252c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f352252c = "LiveGiftFundingSucInterceptor";
    }

    @Override // r62.s
    public void d(LinkedList msgList) {
        String string;
        r7 r7Var;
        j7 j7Var;
        rx3 rx3Var;
        com.tencent.mm.protobuf.g byteString;
        j7 j7Var2;
        kotlin.jvm.internal.o.g(msgList, "msgList");
        Iterator it = msgList.iterator();
        while (it.hasNext()) {
            xa1 xa1Var = (xa1) it.next();
            kw1 kw1Var = new kw1();
            com.tencent.mm.protobuf.g byteString2 = xa1Var.getByteString(4);
            byte[] bArrG = byteString2 != null ? byteString2.g() : null;
            if (bArrG == null) {
                kw1Var = null;
            } else {
                try {
                    kw1Var.parseFrom(bArrG);
                } catch (Exception e16) {
                    m2.m("safeParser", "", e16);
                }
            }
            Integer numValueOf = kw1Var != null ? Integer.valueOf(kw1Var.getInteger(2)) : null;
            if (numValueOf != null && numValueOf.intValue() == 2) {
                ((rd5.t0) rd5.t0.f344539d).h(new x(this.f342852a.f363005i, new j82.g(xa1Var), this), this.f352252c);
            } else {
                LiveRoomControllerStore liveRoomControllerStore = nc.F;
                oh5.l lVarR3 = (liveRoomControllerStore == null || (j7Var2 = (j7) liveRoomControllerStore.controller(j7.class)) == null) ? null : j7Var2.R3();
                m2.j(this.f352252c, "msgType = " + xa1Var.getInteger(1) + ", cardStatus = " + lVarR3, null);
                if (lVarR3 != null && !ph5.z.E(new y5[]{y5.f432236m, y5.f432233g, y5.f432234h, y5.f432235i}, lVarR3.f319907d)) {
                    j82.a aVar = new j82.a(xa1Var);
                    kw1 kw1Var2 = aVar.f278518c;
                    if (!(kw1Var2 instanceof kw1)) {
                        kw1Var2 = null;
                    }
                    if (kw1Var2 == null || (byteString = kw1Var2.getByteString(3)) == null) {
                        string = null;
                    } else {
                        z60 z60Var = new z60();
                        z60Var.parseFrom(byteString.g());
                        string = z60Var.getString(0);
                    }
                    LiveRoomControllerStore liveRoomControllerStore2 = nc.F;
                    String string2 = (liveRoomControllerStore2 == null || (j7Var = (j7) liveRoomControllerStore2.controller(j7.class)) == null || (rx3Var = j7Var.f430980s) == null) ? null : rx3Var.getString(5);
                    m2.j(this.f352252c, "local taskId = " + string2 + ", svr taskId = " + string, null);
                    if (string != null && kotlin.jvm.internal.o.b(string2, string)) {
                        LiveRoomControllerStore liveRoomControllerStore3 = nc.F;
                        if ((liveRoomControllerStore3 == null || (r7Var = (r7) liveRoomControllerStore3.controller(r7.class)) == null || !r7Var.f431611w.contains(string)) ? false : true) {
                            m2.j(this.f352252c, "taskId = " + string + " has play yet", null);
                        } else {
                            ((rd5.t0) rd5.t0.f344539d).h(new u(this.f342852a.f363005i, aVar, this), this.f352252c);
                        }
                    }
                }
            }
        }
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20096};
    }
}
