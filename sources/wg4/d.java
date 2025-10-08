package wg4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import i14.g0;
import rg0.j1;

/* loaded from: classes10.dex */
public class d implements ld5.b {

    /* renamed from: a */
    public final /* synthetic */ f f391913a;

    public d(f fVar) {
        this.f391913a = fVar;
    }

    @Override // ld5.b
    public void a(ld5.e eVar) {
        ld5.c cVar = (ld5.c) eVar;
        Integer numValueOf = Integer.valueOf(cVar.f237616a);
        String str = cVar.f237617b;
        f fVar = this.f391913a;
        m2.j("MicroMsg.FingerprintLockOpenDelegate", "prepareAuthKey onResult errCode: %d, errMsg: %s, isCancelled: %b", numValueOf, str, Boolean.valueOf(fVar.f391919h));
        if (fVar.f391919h) {
            return;
        }
        if (cVar.a()) {
            m2.j("MicroMsg.FingerprintLockOpenDelegate", "update wallet lock auth key success", null);
            g gVar = fVar.f391915d;
            if (gVar != null) {
                gVar.e(0, "prepare auth key ok");
            }
            g0.g(0);
            return;
        }
        m2.e("MicroMsg.FingerprintLockOpenDelegate", "error when prepare auth key", null);
        String str2 = cVar.f237617b;
        int i16 = cVar.f237616a;
        if (i16 == 1003) {
            str2 = g0.f266253b;
        } else if (i16 == 1004) {
            str2 = g0.f266254c;
        }
        tm4.i.f365905a.a("5", "2", String.valueOf(i16), str2);
        com.tencent.mm.plugin.walletlock.model.m.b(2, cVar.f237616a, 1L);
        g gVar2 = fVar.f391915d;
        if (gVar2 != null) {
            gVar2.e(2, cVar.f237617b);
        }
        if (cVar.f237616a == 1004) {
            jd5.b.f(3);
            int iIntValue = ((Integer) j1.u().d().m(y2.USERINFO_SOTER_UPLOAD_AK_FAILURE_INT_SYNC, 0)).intValue() + 1;
            g0.g(iIntValue);
            if (iIntValue >= 2) {
                m2.s("MicroMsg.FingerprintLockOpenDelegate", "remove ask", null);
                dd5.a.r();
            }
        }
    }
}
