package d63;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes8.dex */
public class m implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f208410d;

    public m(n nVar) {
        this.f208410d = nVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        if (!j1.b().m()) {
            m2.s("MicroMsg.SimcardService", "account not init.", null);
            return true;
        }
        m2.j("MicroMsg.SimcardService", "CheckMobileSIMType Timer", null);
        n nVar = this.f208410d;
        if (nVar.f208418h == 0) {
            nVar.aa(0);
        } else {
            nVar.aa(3);
        }
        return true;
    }
}
