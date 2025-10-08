package u81;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes8.dex */
public final class m0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f371388d;

    public m0(c1 c1Var) {
        this.f371388d = c1Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        c1 c1Var = this.f371388d;
        t21.h hVarB = c1Var.f371320e.b();
        a0 a0Var = new a0(c1Var);
        t21.l lVar = hVarB.f360319c;
        if (lVar == null) {
            return true;
        }
        hVarB.f360318b.g(new s21.b(hVarB.a(lVar), hVarB.f360319c.f360334a), a0Var);
        return true;
    }
}
