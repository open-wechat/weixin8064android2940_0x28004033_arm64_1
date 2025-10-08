package xm2;

import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;

/* loaded from: classes14.dex */
public final class w6 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderThumbPlayerProxy f425253d;

    public w6(FinderThumbPlayerProxy finderThumbPlayerProxy) {
        this.f425253d = finderThumbPlayerProxy;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        pp2.ma videoViewCallback;
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f425253d;
        long j16 = finderThumbPlayerProxy.K1;
        long j17 = finderThumbPlayerProxy.L1;
        int propertyLong = (int) ((y64.f0) finderThumbPlayerProxy.getPlayer()).getPropertyLong(206);
        finderThumbPlayerProxy.K1 = ((y64.f0) finderThumbPlayerProxy.getPlayer()).getPropertyLong(208);
        long propertyLong2 = ((y64.f0) finderThumbPlayerProxy.getPlayer()).getPropertyLong(209);
        finderThumbPlayerProxy.L1 = propertyLong2;
        if (j16 <= 0 || j17 <= 0) {
            return true;
        }
        long j18 = finderThumbPlayerProxy.K1;
        if (j18 > 999999 || j18 < 0 || propertyLong2 < 0 || propertyLong2 > 999999) {
            return true;
        }
        long j19 = j18 - j16;
        if (j19 - propertyLong > 10 || j19 < 0 || propertyLong2 - j17 < 0 || (videoViewCallback = finderThumbPlayerProxy.getVideoViewCallback()) == null) {
            return true;
        }
        ha haVar = finderThumbPlayerProxy.mediaSource;
        videoViewCallback.r3("", haVar != null ? haVar.f424937c : null, propertyLong, (int) (finderThumbPlayerProxy.K1 - j16), (int) (finderThumbPlayerProxy.L1 - j17));
        return true;
    }
}
