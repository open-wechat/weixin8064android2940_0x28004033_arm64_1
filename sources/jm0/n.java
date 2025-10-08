package jm0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p f280987d;

    public n(p pVar) {
        this.f280987d = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        p pVar = this.f280987d;
        synchronized (pVar.f280963i) {
            if (pVar.f280961g || pVar.f280962h || 0 == pVar.f280991l) {
                m2.j(pVar.f280989j, "finishEncode() already finish " + pVar.hashCode() + ", isFinishEncode:" + pVar.f280961g + ", isRelease:" + pVar.f280962h + ", startTime:" + pVar.f280991l, null);
                return;
            }
            m2.j(this.f280987d.f280989j, "finishEncode() hash:" + this.f280987d.hashCode() + "  isFinishEncode:" + this.f280987d.f280961g + "  startTime:" + this.f280987d.f280991l, null);
            this.f280987d.f280990k.w();
            this.f280987d.f280961g = true;
        }
    }
}
