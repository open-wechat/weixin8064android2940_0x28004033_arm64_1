package s62;

import com.tencent.live.TXLivePluginDef;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.ra;
import java.util.ArrayList;
import java.util.LinkedList;
import qb2.nc;
import wq4.db1;
import wq4.qx1;
import wq4.xa1;
import zd2.e5;

/* loaded from: classes3.dex */
public final class r0 extends r62.s {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
    }

    /* JADX WARN: Removed duplicated region for block: B:222:0x05e3  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x05e8  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0781  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x07d1  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x08b3  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x08b9  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x08c4  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x08ce  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x0a7e  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0a88  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0b9f  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x0bc0  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0bcf  */
    /* JADX WARN: Removed duplicated region for block: B:557:0x08e9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:564:0x0869 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:573:0x0aa3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:578:0x0a34 A[SYNTHETIC] */
    @Override // r62.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(java.util.LinkedList r72) {
        /*
            Method dump skipped, instructions count: 3245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s62.r0.d(java.util.LinkedList):void");
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20004, 20005, 20018, 20026, 20028, 20029, 20039, 20099, 20093, 20094, 20095, 20104, 20102};
    }

    public final void h(LinkedList linkedList) {
        ((f12.d1) ((ra) bv4.n0.c(ra.class))).getClass();
        if (nc.f334689e) {
            return;
        }
        LinkedList linkedList2 = new LinkedList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedList) {
            if (ph5.z.D(new int[]{20104}, ((xa1) obj).getInteger(1))) {
                arrayList.add(obj);
            }
        }
        linkedList2.addAll(arrayList);
        xa1 xa1Var = (xa1) ph5.n0.Y(linkedList2, 0);
        if (xa1Var != null) {
            db1 db1Var = new db1();
            com.tencent.mm.protobuf.g byteString = xa1Var.getByteString(4);
            byte[] bArrG = byteString != null ? byteString.g() : null;
            if (bArrG == null) {
                db1Var = null;
            } else {
                try {
                    db1Var.parseFrom(bArrG);
                } catch (Exception e16) {
                    m2.m("safeParser", "", e16);
                }
            }
            StringBuilder sb6 = new StringBuilder("checkAnchorInviteVisitorMic. inviteInfo:");
            sb6.append(db1Var != null ? Integer.valueOf(db1Var.getInteger(0)) : null);
            sb6.append(", invite_seat_id:");
            sb6.append(db1Var != null ? Integer.valueOf(db1Var.getInteger(1)) : null);
            sb6.append(", confirm_expired_time:");
            sb6.append(db1Var != null ? Long.valueOf(db1Var.getLong(2)) : null);
            m2.j("LiveMicLinkStateInterceptor", sb6.toString(), null);
            LiveMutableData liveMutableData = ((e5) this.f342852a.a(e5.class)).f443750f;
            qx1 qx1Var = new qx1();
            qx1Var.set(0, Integer.valueOf(TXLivePluginDef.ErrorCode.CODE_PARAMNOTFOUND));
            qx1Var.set(2, new com.tencent.mm.protobuf.g(db1Var != null ? db1Var.toByteArray() : null));
            liveMutableData.postValue(qx1Var.toByteArray());
        }
    }
}
