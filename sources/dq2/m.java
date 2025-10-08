package dq2;

import android.os.RemoteException;

/* loaded from: classes10.dex */
public class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b f215486d;

    /* renamed from: e */
    public final /* synthetic */ f f215487e;

    /* renamed from: f */
    public final /* synthetic */ n f215488f;

    public m(n nVar, b bVar, f fVar) {
        this.f215488f = nVar;
        this.f215486d = bVar;
        this.f215487e = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        int[] iArrD;
        int iG;
        bb.e eVarC = this.f215488f.c();
        f fVar = this.f215487e;
        b bVar = this.f215486d;
        if (eVarC == null) {
            if (bVar != null) {
                bVar.a(c.a(fVar.f215477c, -1, -1, -1, -1));
                return;
            }
            return;
        }
        bb.g gVar = eVarC.f13960b;
        bb.j jVar = eVarC.f13959a;
        try {
            iArrD = ((bb.h) jVar).d(gVar);
        } catch (RemoteException unused) {
            iArrD = new int[0];
        }
        l lVar = new l(this);
        if (iArrD != null) {
            eVarC.f13962d = lVar;
            eVarC.f13963e = 0;
            try {
                iG = ((bb.h) jVar).g(gVar, iArrD, null);
            } catch (RemoteException unused2) {
            }
        } else {
            iG = -1;
        }
        if (iG == 0 || bVar == null) {
            return;
        }
        bVar.a(c.a(fVar.f215477c, -1, -1, -1, -1));
    }
}
