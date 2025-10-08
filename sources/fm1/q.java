package fm1;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes10.dex */
public class q implements d4 {

    /* renamed from: d */
    public final /* synthetic */ p f231735d;

    public q(p pVar) {
        this.f231735d = pVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        p pVar = this.f231735d;
        pVar.c();
        pVar.e();
        return true;
    }
}
