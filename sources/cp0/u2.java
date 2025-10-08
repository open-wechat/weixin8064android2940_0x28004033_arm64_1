package cp0;

import js0.m7;

/* loaded from: classes6.dex */
public final class u2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pq0.r f205060d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f205061e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f7 f205062f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(pq0.r rVar, i1 i1Var, f7 f7Var) {
        super(0);
        this.f205060d = rVar;
        this.f205061e = i1Var;
        this.f205062f = f7Var;
    }

    @Override // di5.a
    public Object invoke() {
        pq0.r rVar = this.f205060d;
        pq0.c cVar = rVar instanceof pq0.c ? (pq0.c) rVar : null;
        if (cVar != null) {
            m7 m7Var = (m7) this.f205061e.E3().O3();
            kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.p3(m7Var, null), 3, null);
            float fZ = cVar.z() * 100;
            if (fZ < 0.0f) {
                fZ = 0.0f;
            }
            if (fZ > 100.0f) {
                fZ = 100.0f;
            }
            f7 f7Var = this.f205062f;
            f7Var.setVolume(fZ);
            f7Var.setIsMuted(cVar.A());
        }
        return oh5.f0.f319900a;
    }
}
