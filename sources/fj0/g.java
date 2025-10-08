package fj0;

import mj0.l;

/* loaded from: classes15.dex */
public final class g implements mj0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f229624a;

    public g(h hVar) {
        this.f229624a = hVar;
    }

    @Override // mj0.b
    public void a(boolean z16) {
        if (z16) {
            l lVarA = l.f305588b.a();
            h hVar = this.f229624a;
            lVarA.b(hVar.a(), hVar.f229645u, "may be hit cache");
        }
    }
}
