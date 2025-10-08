package qb2;

/* loaded from: classes3.dex */
public final class w5 implements com.tencent.mm.sdk.platformtools.d4 {
    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        Runnable runnable = x5.f335103b;
        if (runnable == null) {
            return false;
        }
        ah0.v.N("Finder.FinderLiveFeedFlowReporter:onVideoRealPlay", new v5(runnable));
        return false;
    }
}
