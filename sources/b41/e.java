package b41;

import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class e implements g {

    /* renamed from: e */
    public static final e f11854e = new e();

    /* renamed from: d */
    public final /* synthetic */ g f11855d;

    public e() {
        g gVar = (g) uc.f.a(g.class);
        this.f11855d = gVar == null ? f.f11856d : gVar;
    }

    @Override // b41.g
    public boolean F() {
        return this.f11855d.F();
    }

    @Override // b41.g
    public c R3(d scene, h hVar) {
        o.g(scene, "scene");
        return this.f11855d.R3(scene, hVar);
    }

    @Override // b41.g
    public void T(d scene, boolean z16, String token) {
        o.g(scene, "scene");
        o.g(token, "token");
        this.f11855d.T(scene, z16, token);
    }
}
