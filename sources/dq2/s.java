package dq2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class s implements b {

    /* renamed from: a, reason: collision with root package name */
    public int f215492a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f215493b;

    public s(x xVar, d dVar) {
        this.f215493b = dVar;
    }

    @Override // dq2.b
    public void a(c cVar) {
        m2.j("MicroMsg.SoterBiometricPayManager", "authorize pay result: %s, %s", Integer.valueOf(cVar.f215465a), null);
        e eVarA = e.a(cVar);
        boolean z16 = eVarA.f215471a == 0;
        d dVar = this.f215493b;
        if (z16) {
            eVarA.f215472b++;
            dVar.onSuccess(eVarA);
            return;
        }
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int i16 = iCurrentTimeMillis - this.f215492a;
        if (i16 >= 1) {
            eVarA.f215472b++;
            this.f215492a = iCurrentTimeMillis;
        }
        int i17 = eVarA.f215471a;
        if ((i17 == 1) && i16 >= 1) {
            dVar.onRetry(eVarA);
            return;
        }
        if (i17 == 1) {
            m2.j("MicroMsg.SoterBiometricPayManager", "do fast, do nothing", null);
        } else {
            dVar.onFail(eVarA);
        }
    }
}
