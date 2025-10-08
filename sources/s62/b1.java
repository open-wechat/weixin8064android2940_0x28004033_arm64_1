package s62;

import android.os.Bundle;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import qb2.nc;
import wq4.dq2;
import wq4.eq2;
import wq4.fx1;
import wq4.qy3;
import wq4.v12;
import wq4.wd1;
import wq4.xa1;
import zd2.c6;

/* loaded from: classes3.dex */
public final class b1 extends r62.s {

    /* renamed from: c, reason: collision with root package name */
    public final String f352181c;

    /* renamed from: d, reason: collision with root package name */
    public q2 f352182d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f352181c = "LiveProductReplayUpdateInterceptor";
    }

    @Override // r62.s
    public void d(LinkedList msgList) {
        com.tencent.mm.plugin.finder.live.view.k0 k0Var;
        c6 c6Var;
        LiveMutableData liveMutableData;
        kotlin.jvm.internal.o.g(msgList, "msgList");
        xa1 xa1Var = (xa1) ph5.n0.i0(msgList);
        if (xa1Var != null) {
            wd1 wd1Var = new wd1();
            com.tencent.mm.protobuf.g byteString = xa1Var.getByteString(4);
            com.tencent.mm.protobuf.e eVar = null;
            byte[] bArrG = byteString != null ? byteString.g() : null;
            if (bArrG == null) {
                wd1Var = null;
            } else {
                try {
                    wd1Var.parseFrom(bArrG);
                } catch (Exception e16) {
                    m2.m("safeParser", "", e16);
                }
            }
            String str = this.f352181c;
            if (wd1Var == null) {
                m2.e(str, "parsing shop info failed", null);
                return;
            }
            if (wd1Var.getInteger(0) == 1) {
                qy3 qy3Var = new qy3();
                com.tencent.mm.protobuf.g byteString2 = wd1Var.getByteString(1);
                byte[] bArrG2 = byteString2 != null ? byteString2.g() : null;
                if (bArrG2 == null) {
                    qy3Var = null;
                } else {
                    try {
                        qy3Var.parseFrom(bArrG2);
                    } catch (Exception e17) {
                        m2.m("safeParser", "", e17);
                    }
                }
                if (qy3Var != null) {
                    dq2 dq2Var = new dq2();
                    dq2Var.set(0, Long.valueOf(qy3Var.getLong(1)));
                    zd2.v0 v0Var = (zd2.v0) nc.f334681a.i(zd2.v0.class);
                    dq2Var.set(1, v0Var != null ? v0Var.E3 : null);
                    m2.j(str, "start SyncGoods " + qy3Var.getLong(1), null);
                    nc.f334695h.e(qy3Var.getInteger(0), dq2Var, new z0(this, qy3Var, eq2.class), false);
                    return;
                }
                return;
            }
            if (wd1Var.getInteger(0) == 2) {
                v12 v12Var = new v12();
                com.tencent.mm.protobuf.g byteString3 = wd1Var.getByteString(1);
                byte[] bArrG3 = byteString3 != null ? byteString3.g() : null;
                if (bArrG3 != null) {
                    try {
                        v12Var.parseFrom(bArrG3);
                        eVar = v12Var;
                    } catch (Exception e18) {
                        m2.m("safeParser", "", e18);
                    }
                }
                if (eVar == null || (c6Var = (c6) nc.f334681a.i(c6.class)) == null || (liveMutableData = c6Var.f443649l1) == null) {
                    return;
                }
                liveMutableData.postValue(eVar);
                return;
            }
            if (wd1Var.getInteger(0) != 3) {
                if (wd1Var.getInteger(0) == 4) {
                    q2 q2Var = this.f352182d;
                    if (q2Var != null) {
                        o2.a(q2Var, null, 1, null);
                    }
                    this.f352182d = kotlinx.coroutines.l.d(this.f342852a.f363005i, null, null, new a1(wd1Var, this, null), 3, null);
                    return;
                }
                return;
            }
            fx1 fx1Var = new fx1();
            com.tencent.mm.protobuf.g byteString4 = wd1Var.getByteString(1);
            byte[] bArrG4 = byteString4 != null ? byteString4.g() : null;
            if (bArrG4 != null) {
                try {
                    fx1Var.parseFrom(bArrG4);
                    eVar = fx1Var;
                } catch (Exception e19) {
                    m2.m("safeParser", "", e19);
                }
            }
            if (eVar == null || eVar.getInteger(0) != 0 || (k0Var = nc.f334687d) == null) {
                return;
            }
            aj0.b bVar = aj0.b.X4;
            Bundle bundle = new Bundle();
            bundle.putLong("PARAM_FINDER_LIVE_SHOPPING_OPEN_PRICE_ID", eVar.getLong(1));
            k0Var.statusChange(bVar, bundle);
        }
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20054};
    }
}
