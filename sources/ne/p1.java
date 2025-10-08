package ne;

import android.content.Context;

/* loaded from: classes8.dex */
public final class p1 extends le.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s1 f310628a;

    public p1(s1 s1Var) {
        this.f310628a = s1Var;
    }

    @Override // le.b
    public Context b() {
        com.tencent.luggage.sdk.jsapi.component.b bVar = (com.tencent.luggage.sdk.jsapi.component.b) this.f310628a.f310637e.F();
        if (bVar != null) {
            return bVar.L0();
        }
        return null;
    }
}
