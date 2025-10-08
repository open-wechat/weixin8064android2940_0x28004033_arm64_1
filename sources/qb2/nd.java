package qb2;

/* loaded from: classes3.dex */
public final class nd implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f334715d;

    public nd(long j16) {
        this.f334715d = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("enterLive liveId:");
        long j16 = this.f334715d;
        sb6.append(j16);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveExceptionMonitor", sb6.toString(), null);
        com.tencent.mm.sdk.platformtools.r4 r4VarM = com.tencent.mm.sdk.platformtools.r4.M("live_exception_monitor");
        r4VarM.putLong("PARAM_LIVE_ID", j16);
        r4VarM.putBoolean("PARAM_IS_SCREEN_OFF", false);
        r4VarM.putBoolean("PARAM_IS_FLOAT", false);
        r4VarM.putBoolean("PARAM_IS_FOREGROUND", true);
    }
}
