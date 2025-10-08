package rg2;

import wq4.a21;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class e0 implements s00.u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ sf2.f1 f345689a;

    public e0(sf2.f1 f1Var) {
        this.f345689a = f1Var;
    }

    @Override // s00.u0
    public void onLiveStatusCallback(long j16, int i16, Object obj) {
        jp1 liveInfo;
        sf2.f1 f1Var = this.f345689a;
        jp1 liveInfo2 = f1Var.getFeedObject().getLiveInfo();
        if ((liveInfo2 != null ? liveInfo2.getLong(0) : 0L) != j16 || !(obj instanceof a21)) {
            StringBuilder sb6 = new StringBuilder("#refreshLiveStatus, local liveId:");
            jp1 liveInfo3 = f1Var.getFeedObject().getLiveInfo();
            sb6.append(liveInfo3 != null ? Long.valueOf(liveInfo3.getLong(0)) : null);
            sb6.append(" resp live id ");
            sb6.append(j16);
            sb6.append(",liveInfoResp:");
            sb6.append(obj);
            sb6.append('!');
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", sb6.toString(), null);
            return;
        }
        StringBuilder sb7 = new StringBuilder("change liveStatus,cur feed:");
        sb7.append(f1Var.getFeedObject().getNickName());
        sb7.append(" status:");
        jp1 liveInfo4 = f1Var.getFeedObject().getLiveInfo();
        sb7.append(liveInfo4 != null ? Integer.valueOf(liveInfo4.getInteger(2)) : null);
        sb7.append(", liveStatus:");
        sb7.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", sb7.toString(), null);
        if (i16 <= 0 || (liveInfo = f1Var.getFeedObject().getLiveInfo()) == null) {
            return;
        }
        liveInfo.set(2, Integer.valueOf(i16));
    }
}
