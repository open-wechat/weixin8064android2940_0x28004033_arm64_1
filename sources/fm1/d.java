package fm1;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class d implements d4 {

    /* renamed from: d */
    public final /* synthetic */ g f231660d;

    public d(g gVar) {
        this.f231660d = gVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        m2.j("MicroMsg.CardCodeMgr", "onTimerExpired, do request code", null);
        g gVar = this.f231660d;
        gVar.a(gVar.f231666e);
        gVar.e();
        return true;
    }
}
