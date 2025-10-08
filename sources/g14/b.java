package g14;

import com.tencent.mm.sdk.platformtools.m2;
import gd5.r;
import i14.b0;
import i14.d0;

/* loaded from: classes15.dex */
public class b implements ld5.b {

    /* renamed from: a */
    public final /* synthetic */ m f235112a;

    public b(m mVar) {
        this.f235112a = mVar;
    }

    @Override // ld5.b
    public void a(ld5.e eVar) {
        ld5.c cVar = (ld5.c) eVar;
        m2.j("MicroMsg.SoterControllerFingerprint", "hy: update mp auth key result: errcode: %d, errmsg: %s", Integer.valueOf(cVar.f237616a), cVar.f237617b);
        m mVar = this.f235112a;
        mVar.b();
        if (cVar.a()) {
            m.h(mVar, false);
            n nVar = mVar.f235142i;
            if (nVar != null) {
                ((k14.a) nVar).f285605a.f161859m = (r) cVar.f297893c;
            }
        } else {
            b0.a(2, cVar.f237616a, 1L);
        }
        int i16 = cVar.f237616a;
        d0 d0Var = mVar.f235135b;
        if (i16 == 1006) {
            m2.e("MicroMsg.SoterControllerFingerprint", "hy: model is null", null);
            d0Var.f266243a = 90007;
            d0Var.f266244b = "auth key can not be retrieved";
            mVar.c();
            return;
        }
        if (i16 == 6) {
            jd5.b.f(mVar.f235141h);
            d0Var.f266243a = 90007;
            d0Var.f266244b = "auth key generate failed";
            mVar.c();
            return;
        }
        if (i16 == 1004) {
            m2.j("MicroMsg.SoterControllerFingerprint", "hy: update auth key failed. remove auth key", null);
            jd5.b.f(mVar.f235141h);
            d0Var.f266243a = 90007;
            d0Var.f266244b = "auth key update error";
            mVar.c();
        }
    }
}
