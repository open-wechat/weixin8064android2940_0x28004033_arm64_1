package s72;

import wq4.qx1;
import wq4.w42;

/* loaded from: classes3.dex */
public final class i2 extends g6 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l2 f353009b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(l2 l2Var, Class cls) {
        super(cls);
        this.f353009b = l2Var;
    }

    @Override // s72.g6
    public void a(com.tencent.mm.protobuf.f fVar) {
        qx1 qx1Var;
        qd2.t tVar;
        w42 result = (w42) fVar;
        kotlin.jvm.internal.o.g(result, "result");
        l2 l2Var = this.f353009b;
        com.tencent.mm.sdk.platformtools.m2.j(l2Var.f353094e, "[startPollingPromoteInfo] resp = " + ah0.b0.g(result), null);
        l2Var.f353096g = result.getByteString(6);
        int integer = result.getInteger(0);
        String str = l2Var.f353094e;
        if (integer == 1) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "[startPollingPromoteInfo] return sync no op", null);
            return;
        }
        if (result.getInteger(1) != 0) {
            if (result.getInteger(2) <= 0 || (qx1Var = (qx1) result.getCustom(3)) == null) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j(str, "[startPollingPromoteInfo] notify to replace, currentInfo:" + ah0.b0.g(result), null);
            kotlinx.coroutines.flow.i2 i2Var = l2Var.f353095f;
            if (i2Var == null) {
                return;
            }
            md2.k4 k4Var = md2.k4.f304092a;
            byte[] byteArray = qx1Var.toByteArray();
            kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
            ((kotlinx.coroutines.flow.g3) i2Var).i(k4Var.I2(byteArray));
            return;
        }
        kotlinx.coroutines.flow.i2 i2Var2 = l2Var.f353095f;
        if (i2Var2 == null || (tVar = (qd2.t) ((kotlinx.coroutines.flow.g3) i2Var2).getValue()) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "[startPollingPromoteInfo] notify to del, currentInfo:" + ah0.b0.g(tVar.b()), null);
        if (result.getLong(4) == 0 || result.getLong(4) != tVar.f335623d) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "[startPollingPromoteInfo] notify to del but return, currentInfo:" + ah0.b0.g(tVar.b()) + ",svrCurrentPromoteId:" + result.getLong(4), null);
            return;
        }
        qx1 qx1Var2 = (qx1) result.getCustom(3);
        l2Var.f353097h = qx1Var2 != null ? qx1Var2.getByteString(6) : null;
        kotlinx.coroutines.flow.i2 i2Var3 = l2Var.f353095f;
        if (i2Var3 == null) {
            return;
        }
        ((kotlinx.coroutines.flow.g3) i2Var3).i(null);
    }
}
