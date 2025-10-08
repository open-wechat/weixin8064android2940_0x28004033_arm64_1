package wg4;

import com.tencent.mm.sdk.platformtools.m2;
import gd5.s;
import z00.o;

/* loaded from: classes10.dex */
public class l implements o {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.walletlock.model.f f391930a;

    public l(n nVar, com.tencent.mm.plugin.walletlock.model.f fVar) {
        this.f391930a = fVar;
    }

    @Override // z00.o
    public void a(ld5.a aVar) {
        com.tencent.mm.plugin.walletlock.model.l.instance.f171338e = (s) aVar.f297893c;
        this.f391930a.onResult(aVar.f237616a, aVar.f237617b);
    }

    @Override // z00.o
    public void b() {
        this.f391930a.a();
    }

    @Override // z00.o
    public void c(int i16, ld5.a aVar) {
        tm4.i.f365905a.a("5", "3", String.valueOf(aVar.f237616a), aVar.f237617b);
        com.tencent.mm.plugin.walletlock.model.m.b(3, aVar.f237616a, 1L);
        com.tencent.mm.plugin.walletlock.model.f fVar = this.f391930a;
        if (i16 == 1) {
            if (fVar != null) {
                fVar.onResult(1, "not match");
                return;
            }
            return;
        }
        int i17 = aVar.f237616a;
        if (i17 == 1021 || i17 == 1022) {
            m2.j("MicroMsg.SoterFingerprintAuthManager", "too many trial", null);
            if (fVar != null) {
                fVar.onResult(3, "too many trial");
                return;
            }
            return;
        }
        if (i17 == 1020 || i17 == 1029) {
            m2.j("MicroMsg.SoterFingerprintAuthManager", "user cancelled", null);
            if (fVar != null) {
                fVar.onResult(4, "user cancelled");
                return;
            }
            return;
        }
        if (i17 == 1012) {
            if (fVar != null) {
                fVar.onResult(8, "no fingerprint enrolled in system");
            }
        } else if (fVar != null) {
            fVar.onResult(2, aVar.f237617b);
        }
    }
}
