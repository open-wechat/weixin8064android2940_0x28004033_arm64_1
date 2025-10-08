package rc2;

import android.os.Bundle;
import md2.k4;
import qb2.y8;
import sf2.j5;
import wq4.qx1;
import wq4.w42;
import zd2.c6;

/* loaded from: classes3.dex */
public final class c2 extends y8 {

    /* renamed from: b */
    public final /* synthetic */ d2 f344165b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(d2 d2Var, Class cls) {
        super(cls);
        this.f344165b = d2Var;
    }

    @Override // qb2.y8
    public void b(com.tencent.mm.protobuf.f fVar) {
        qx1 qx1Var;
        w42 result = (w42) fVar;
        kotlin.jvm.internal.o.g(result, "result");
        d2 d2Var = this.f344165b;
        com.tencent.mm.sdk.platformtools.m2.j(d2Var.f344170m, "[startPollingPromoteInfo] resp = " + ah0.b0.g(result), null);
        ((c6) d2Var.business(c6.class)).L = result.getByteString(6);
        int integer = result.getInteger(0);
        String str = d2Var.f344170m;
        if (integer == 1) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "[startPollingPromoteInfo] return sync no op", null);
            return;
        }
        if (result.getInteger(1) == 0) {
            j5 j5Var = ((c6) d2Var.business(c6.class)).f443668w;
            qd2.t tVar = j5Var instanceof qd2.t ? (qd2.t) j5Var : null;
            if (tVar != null) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "[startPollingPromoteInfo] notify to del, currentInfo:" + ah0.b0.g(tVar.b()), null);
                if (result.getLong(4) == 0 || result.getLong(4) != tVar.f335623d) {
                    com.tencent.mm.sdk.platformtools.m2.j(str, "[startPollingPromoteInfo] notify to del but return, currentInfo:" + ah0.b0.g(tVar.b()) + ",svrCurrentPromoteId:" + result.getLong(4), null);
                    return;
                }
                c6 c6Var = (c6) d2Var.business(c6.class);
                qx1 qx1Var2 = (qx1) result.getCustom(3);
                c6Var.K = qx1Var2 != null ? qx1Var2.getByteString(6) : null;
                aj0.b bVar = aj0.b.H2;
                Bundle bundle = new Bundle();
                bundle.putBoolean("PARAM_FINDER_LIVE_PROMOTE_DELETE_BY_ANCHOR", true);
                d2Var.L3(bVar, bundle);
                return;
            }
            return;
        }
        if (result.getInteger(2) <= 0 || (qx1Var = (qx1) result.getCustom(3)) == null) {
            return;
        }
        long j16 = ((c6) d2Var.business(c6.class)).f443644J;
        com.tencent.mm.sdk.platformtools.m2.j(str, "[startPollingPromoteInfo] notify to replace, promoteIdHideByVisitor:" + j16 + ", currentInfo:" + ah0.b0.g(result), null);
        if (qx1Var.getLong(4) != j16 || !kotlin.jvm.internal.o.b(qx1Var.getString(13), result.getString(5))) {
            aj0.b bVar2 = aj0.b.G2;
            Bundle bundle2 = new Bundle();
            bundle2.putByteArray("PARAM_FINDER_LIVE_PROMOTE_DATA", qx1Var.toByteArray());
            d2Var.L3(bVar2, bundle2);
            return;
        }
        c6 c6Var2 = (c6) d2Var.business(c6.class);
        k4 k4Var = k4.f304092a;
        byte[] byteArray = qx1Var.toByteArray();
        kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
        c6Var2.Q3(k4Var.I2(byteArray));
        com.tencent.mm.sdk.platformtools.m2.j(str, "[startPollingPromoteInfo] promoteIdHideByVisitor(" + j16 + ") == new_promote_info.id:(" + qx1Var.getLong(4) + "), local sub_id(it.sub_id) == resp.sub_id(" + result.getString(5) + "), only update data ", null);
    }
}
