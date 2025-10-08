package xm2;

import com.tencent.mars.cdn.CdnLogic;

/* loaded from: classes14.dex */
public final class x6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ha f425272d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f425273e;

    public x6(ha haVar, long j16) {
        this.f425272d = haVar;
        this.f425273e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CdnLogic.updateVideoPlaybackTimetick(this.f425272d.f424937c, this.f425273e / 1000.0d);
    }
}
