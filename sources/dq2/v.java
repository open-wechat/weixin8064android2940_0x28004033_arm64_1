package dq2;

import com.tencent.mm.sdk.platformtools.m2;
import cq2.d2;

/* loaded from: classes10.dex */
public class v implements z00.p {

    /* renamed from: a */
    public final /* synthetic */ w f215498a;

    public v(w wVar) {
        this.f215498a = wVar;
    }

    @Override // z00.p
    public void a(int i16) {
    }

    @Override // z00.p
    public void b(ld5.c cVar) {
        this.f215498a.f215501f.getClass();
        i14.n.c(2, cVar.f237616a, 1L);
    }

    @Override // z00.p
    public void c(ld5.c cVar) {
        m2.j("MicroMsg.SoterBiometricPayManager", "hy: gen auth key onResult: errCode: %d, errMsg: %s", Integer.valueOf(cVar.f237616a), cVar.f237617b);
        this.f215498a.f215501f.getClass();
        d2.IML.h();
    }
}
