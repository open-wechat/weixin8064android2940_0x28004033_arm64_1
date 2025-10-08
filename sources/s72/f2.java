package s72;

import kotlin.coroutines.Continuation;
import wq4.v42;

/* loaded from: classes3.dex */
public final class f2 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l2 f352939d;

    public f2(l2 l2Var) {
        this.f352939d = l2Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        x6 x6Var;
        qd2.t tVar;
        l2 l2Var = this.f352939d;
        kotlinx.coroutines.flow.i2 i2Var = l2Var.f353095f;
        v42 v42VarM3 = l2Var.M3((i2Var == null || (tVar = (qd2.t) ((kotlinx.coroutines.flow.g3) i2Var).getValue()) == null) ? null : md2.k4.f304092a.J2(tVar));
        com.tencent.mm.sdk.platformtools.m2.j(l2Var.f353094e, "[updatePollingData] update polling extBUf = " + v42VarM3.getByteString(1) + ", current_promoting_id = " + v42VarM3.getLong(0) + ", promote_info_buffer = " + v42VarM3.getByteString(2) + ", ext_buffer = " + v42VarM3.getByteString(1), null);
        e2 e2Var = (e2) l2Var.A3(e2.class);
        if (e2Var != null && (x6Var = e2Var.f352900f) != null) {
            x6Var.d().post(new v6(10, v42VarM3, x6Var));
        }
        return oh5.f0.f319900a;
    }
}
