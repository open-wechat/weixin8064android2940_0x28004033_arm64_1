package ub0;

import com.tencent.mm.app.l2;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class k implements l2 {

    /* renamed from: d */
    public final /* synthetic */ q f371778d;

    public k(q qVar) {
        this.f371778d = qVar;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        this.f371778d.getClass();
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        q qVar = this.f371778d;
        qVar.getClass();
        m2.j("MicroMsg.WebSearchCommonSyncRedDotFSC", "requestRedDotSync by configs.", null);
        qVar.J3(3003, 8, true, null);
    }
}
