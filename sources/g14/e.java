package g14;

import com.tencent.mm.sdk.platformtools.m2;
import i14.b0;
import i14.d0;

/* loaded from: classes15.dex */
public class e implements ld5.b {

    /* renamed from: a */
    public final /* synthetic */ m f235116a;

    public e(m mVar) {
        this.f235116a = mVar;
    }

    @Override // ld5.b
    public void a(ld5.e eVar) {
        ld5.a aVar = (ld5.a) eVar;
        m2.j("MicroMsg.SoterControllerFingerprint", "request authentication result errCode: %d, errMsg: %s", Integer.valueOf(aVar.f237616a), aVar.f237617b);
        m mVar = this.f235116a;
        mVar.f235125j = false;
        if (aVar.a()) {
            mVar.f235132q.postDelayed(new d(this, aVar), 500L);
            return;
        }
        b0.a(3, aVar.f237616a, 1L);
        int i16 = aVar.f237616a;
        d0 d0Var = mVar.f235135b;
        if (i16 == 1007 || i16 == 1015) {
            m2.j("MicroMsg.SoterControllerFingerprint", "hy: start authen error, maybe key invalid. remove former key and give suggestion", null);
            jd5.b.f(mVar.f235141h);
            d0Var.f266243a = 90007;
            d0Var.f266244b = "start fingerprint authen failed";
        } else if (i16 == 1021) {
            d0Var.f266243a = 90010;
            d0Var.f266244b = "authenticate freeze. please try again later";
        } else {
            d0Var.f266243a = 90007;
            d0Var.f266244b = "authenticate error: " + aVar.f237617b;
        }
        mVar.c();
    }
}
