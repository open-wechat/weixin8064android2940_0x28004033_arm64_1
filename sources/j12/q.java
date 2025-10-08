package j12;

import kotlin.jvm.internal.g0;

/* loaded from: classes9.dex */
public final class q implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t f276021d;

    /* renamed from: e */
    public final /* synthetic */ g0 f276022e;

    /* renamed from: f */
    public final /* synthetic */ q12.b f276023f;

    /* renamed from: g */
    public final /* synthetic */ q12.j f276024g;

    public q(t tVar, g0 g0Var, q12.b bVar, q12.j jVar) {
        this.f276021d = tVar;
        this.f276022e = g0Var;
        this.f276023f = bVar;
        this.f276024g = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (p12.b bVar : this.f276021d.p3().f332220g) {
            long j16 = this.f276022e.f292780d;
            q12.b account = this.f276023f;
            q12.j jVar = this.f276024g;
            if (j16 < 0) {
                String source = jVar.name();
                bVar.getClass();
                kotlin.jvm.internal.o.g(account, "account");
                kotlin.jvm.internal.o.g(source, "source");
            } else {
                String source2 = jVar.name();
                bVar.getClass();
                kotlin.jvm.internal.o.g(account, "account");
                kotlin.jvm.internal.o.g(source2, "source");
            }
        }
    }
}
