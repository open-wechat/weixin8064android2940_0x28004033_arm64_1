package f14;

import com.tencent.mm.sdk.platformtools.m2;
import i14.n;

/* loaded from: classes15.dex */
public class k implements ld5.b {

    /* renamed from: a */
    public final /* synthetic */ l f225683a;

    public k(l lVar) {
        this.f225683a = lVar;
    }

    @Override // ld5.b
    public void a(ld5.e eVar) {
        ld5.c cVar = (ld5.c) eVar;
        m2.j("MicroMsg.SoterNetDelegateUtil", "generate and upload ask onResult errCode: %d, errMsg: %s", Integer.valueOf(cVar.f237616a), cVar.f237617b);
        boolean zA = cVar.a();
        l lVar = this.f225683a;
        if (zA) {
            a aVar = lVar.f225684a;
            if (aVar != null) {
                ((f) aVar).f225673a.K();
                return;
            }
            return;
        }
        n.c(1, cVar.f237616a, 1L);
        a aVar2 = lVar.f225684a;
        if (aVar2 != null) {
            ((f) aVar2).f225673a.L(3, cVar.f237616a, cVar.f237617b);
        }
    }
}
