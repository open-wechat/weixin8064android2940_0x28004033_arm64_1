package dq2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class k implements b {

    /* renamed from: a, reason: collision with root package name */
    public int f215483a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f215484b;

    public k(n nVar, d dVar) {
        this.f215484b = dVar;
    }

    @Override // dq2.b
    public void a(c cVar) {
        m2.j("MicroMsg.HuaweiBiometricPayManagerImpl", "authorize pay result: %s, %s", Integer.valueOf(cVar.f215465a), null);
        e eVarA = e.a(cVar);
        boolean z16 = eVarA.f215471a == 0;
        d dVar = this.f215484b;
        if (z16) {
            eVarA.f215472b++;
            dVar.onSuccess(eVarA);
            return;
        }
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int i16 = iCurrentTimeMillis - this.f215483a;
        if (i16 >= 1) {
            eVarA.f215472b++;
            this.f215483a = iCurrentTimeMillis;
        }
        if (!(eVarA.f215471a == 1) || eVarA.f215472b >= 3 || i16 < 1) {
            dVar.onFail(eVarA);
        } else {
            dVar.onRetry(eVarA);
        }
    }
}
