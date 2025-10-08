package rc2;

import kotlin.coroutines.Continuation;
import md2.k4;
import qb2.nc;
import sf2.j5;
import wq4.qx1;
import wq4.v42;
import wq4.w42;
import zd2.c6;

/* loaded from: classes3.dex */
public final class a2 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d2 f344149d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qx1 f344150e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Boolean f344151f;

    public a2(d2 d2Var, qx1 qx1Var, Boolean bool) {
        this.f344149d = d2Var;
        this.f344150e = qx1Var;
        this.f344151f = bool;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        com.tencent.mm.protobuf.g byteString;
        String string;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        d2 d2Var = this.f344149d;
        com.tencent.mm.sdk.platformtools.m2.j(d2Var.f344170m, "joinLive = " + zBooleanValue + ", live = " + d2Var.N3(), null);
        np2.b bVar = np2.b.f313277b;
        qx1 qx1VarJ2 = this.f344150e;
        ah0.z.a(bVar, "pollingPromoteInfoWithoutJoinLive", zBooleanValue, null, null, false, false, new z1(d2Var, qx1VarJ2), 60, null);
        if (zBooleanValue) {
            if (qx1VarJ2 == null) {
                j5 j5Var = ((c6) d2Var.business(c6.class)).f443668w;
                qx1VarJ2 = j5Var != null ? k4.f304092a.J2(j5Var) : null;
            }
            long j16 = ((c6) d2Var.business(c6.class)).f443644J;
            v42 v42Var = new v42();
            v42Var.set(0, Long.valueOf(qx1VarJ2 != null ? qx1VarJ2.getLong(4) : j16));
            if (qx1VarJ2 == null || (byteString = qx1VarJ2.getByteString(6)) == null) {
                byteString = ((c6) d2Var.business(c6.class)).K;
            }
            boolean zBooleanValue2 = true;
            v42Var.set(1, byteString);
            v42Var.set(2, qx1VarJ2 != null ? qx1VarJ2.getByteString(2) : null);
            Boolean bool = this.f344151f;
            if (bool != null) {
                zBooleanValue2 = bool.booleanValue();
            } else if (j16 <= 0) {
                zBooleanValue2 = false;
            }
            v42Var.set(3, Boolean.valueOf(zBooleanValue2));
            if (qx1VarJ2 == null || (string = qx1VarJ2.getString(13)) == null) {
                string = "";
            }
            v42Var.set(4, string);
            v42Var.set(5, ((c6) d2Var.business(c6.class)).L);
            com.tencent.mm.sdk.platformtools.m2.j(d2Var.f344170m, "[startPollingPromoteInfoInternal-" + d2Var.N3() + "] req:" + ah0.b0.g(v42Var), null);
            nc.f334695h.e(10, v42Var, new c2(d2Var, w42.class), false);
        }
        return oh5.f0.f319900a;
    }
}
