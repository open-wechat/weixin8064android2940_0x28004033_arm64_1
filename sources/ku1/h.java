package ku1;

import com.tencent.mm.storage.r4;
import wq4.xe3;

/* loaded from: classes5.dex */
public final class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ xe3 f294080d;

    /* renamed from: e */
    public final /* synthetic */ i f294081e;

    public h(xe3 xe3Var, i iVar) {
        this.f294080d = xe3Var;
        this.f294081e = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        uu4.z zVar;
        xe3 xe3Var = this.f294080d;
        if (xe3Var != null) {
            i iVar = this.f294081e;
            int i16 = iVar.f294083d;
            ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
            r4 r4VarF = r4.f();
            synchronized (r4VarF.f183736a) {
                zVar = r4VarF.f183742g;
            }
            zVar.x0(iVar.f294083d, xe3Var);
        }
    }
}
