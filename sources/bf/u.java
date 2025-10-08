package bf;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes8.dex */
public final class u implements d4 {

    /* renamed from: d */
    public final /* synthetic */ o0 f14991d;

    public u(o0 o0Var) {
        this.f14991d = o0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        o0 o0Var = this.f14991d;
        t21.h hVarC = o0Var.f14945e.c();
        t tVar = new t(o0Var);
        t21.l lVar = hVarC.f360319c;
        if (lVar == null) {
            return true;
        }
        hVarC.f360318b.g(new s21.a(hVarC.a(lVar), hVarC.f360319c.f360334a), tVar);
        return true;
    }
}
