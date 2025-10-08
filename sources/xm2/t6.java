package xm2;

import com.tencent.mars.cdn.CdnLogic;

/* loaded from: classes14.dex */
public final class t6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f425199d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f425200e;

    public t6(kotlin.jvm.internal.h0 h0Var, long j16) {
        this.f425199d = h0Var;
        this.f425200e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CdnLogic.updateVideoPlaybackTimetick((String) this.f425199d.f292782d, this.f425200e / 1000.0d);
    }
}
