package l;

import java.util.Set;

/* loaded from: classes11.dex */
public final class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f294804d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f294805e;

    public u(t tVar, p pVar) {
        this.f294804d = tVar;
        this.f294805e = pVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        t tVar = this.f294804d;
        Set setF = tVar.f();
        p pVar = this.f294805e;
        if (setF.contains(pVar)) {
            kb5.f fVarB = pVar.b(tVar.f294795a);
            boolean zD = fVarB.f288287e.d();
            o oVar = fVarB.f288287e;
            if (zD || oVar.c()) {
                setF.remove(pVar);
                c.a.j(tVar, pVar, oVar, fVarB.f288286d.f288285f);
            }
        }
    }
}
