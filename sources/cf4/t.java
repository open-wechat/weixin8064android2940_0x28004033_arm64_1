package cf4;

import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.y0;
import wq4.dg5;
import wq4.h50;
import wq4.yz4;

/* loaded from: classes10.dex */
public final class t implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ u f23467a;

    /* renamed from: b */
    public final /* synthetic */ yz4 f23468b;

    public t(u uVar, yz4 yz4Var) {
        this.f23467a = uVar;
        this.f23468b = yz4Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        dg5 dg5Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("WeCoinConsumeLogic", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b), fVar.f66522c);
        h50 h50Var = (h50) fVar.f66523d;
        boolean zG = ff4.h.g(fVar);
        oh5.f0 f0Var = oh5.f0.f319900a;
        u uVar = this.f23467a;
        if (!zG) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1581, 74);
            m2.j("WeCoinConsumeLogic", "success, balance: %s", Long.valueOf(h50Var.f400537d));
            ff4.h.l(h50Var.f400537d);
            long j16 = h50Var.f400537d;
            uVar.getClass();
            m2.j("WeCoinConsumeLogic", oa.b.SUCCESS, null);
            uVar.e();
            uVar.f23469a.f237855c.invoke(new ge4.b(j16));
            return f0Var;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1581, 75);
        int i16 = fVar.f66521b;
        if (i16 == 10001 && h50Var != null && (dg5Var = h50Var.f400538e) != null) {
            m2.j("WeCoinConsumeLogic", "retry, retry time: %s", Integer.valueOf(dg5Var.f397358d));
            return kotlinx.coroutines.l.d(y0.b(), null, null, new s(h50Var, uVar, this.f23468b, null), 3, null);
        }
        if (i16 == 10003) {
            uVar.d(new ge4.a(ge4.j.f237846e));
            return f0Var;
        }
        uVar.d(new ge4.a(ge4.j.f237845d));
        return f0Var;
    }
}
