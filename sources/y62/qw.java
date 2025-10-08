package y62;

import wq4.qm1;
import wq4.ye4;

/* loaded from: classes3.dex */
public final class qw extends qb2.y8 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ rw f431578b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qw(rw rwVar, Class cls) {
        super(cls);
        this.f431578b = rwVar;
    }

    @Override // qb2.y8
    public void a(int i16, String errMsg) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        com.tencent.mm.sdk.platformtools.m2.j(this.f431578b.f431654m, "[polling] failed. retCode = " + i16 + ", errMsg = " + errMsg, null);
    }

    @Override // qb2.y8
    public void b(com.tencent.mm.protobuf.f fVar) {
        qm1 result = (qm1) fVar;
        kotlin.jvm.internal.o.g(result, "result");
        rw rwVar = this.f431578b;
        com.tencent.mm.sdk.platformtools.m2.j(rwVar.f431654m, "info: " + ah0.b0.g(result), null);
        rwVar.f431659r = false;
        ((zd2.c6) rwVar.business(zd2.c6.class)).f443663t1.postValue((ye4) result.getCustom(0));
        if (result.getBoolean(1)) {
            String str = rwVar.f431656o + result.getString(2);
            com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H(rwVar.f431655n);
            long j16 = r4VarH.getLong(str, -1L);
            long jC = nt0.kc.c();
            if (j16 < 0) {
                ye4 ye4Var = (ye4) result.getCustom(0);
                if (ye4Var != null) {
                    rwVar.R3(ye4Var);
                }
                r4VarH.putLong(str, jC);
            }
            kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new dw(r4VarH, jC, null), 2, null);
        }
    }
}
