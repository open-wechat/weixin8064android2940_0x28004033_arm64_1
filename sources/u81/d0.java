package u81;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes8.dex */
public final class d0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f371332d;

    public d0(c1 c1Var) {
        this.f371332d = c1Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        c1 c1Var = this.f371332d;
        t21.h hVarB = c1Var.f371320e.b();
        c0 c0Var = new c0(c1Var);
        t21.l lVar = hVarB.f360319c;
        if (lVar == null) {
            return true;
        }
        hVarB.f360318b.g(new s21.a(hVarB.a(lVar), hVarB.f360319c.f360334a), c0Var);
        return true;
    }
}
