package j12;

import java.util.HashSet;

/* loaded from: classes9.dex */
public final class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ HashSet f276017d;

    /* renamed from: e */
    public final /* synthetic */ t f276018e;

    /* renamed from: f */
    public final /* synthetic */ q12.j f276019f;

    public o(HashSet hashSet, t tVar, q12.j jVar) {
        this.f276017d = hashSet;
        this.f276018e = tVar;
        this.f276019f = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (q12.b bVar : this.f276017d) {
            for (p12.b bVar2 : this.f276018e.p3().f332220g) {
                kotlin.jvm.internal.o.d(bVar);
                ((i) bVar2).c(bVar, this.f276019f.name());
            }
        }
    }
}
