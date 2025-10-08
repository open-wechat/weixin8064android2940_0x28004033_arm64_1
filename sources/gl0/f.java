package gl0;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes6.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f254093d;

    public f(m mVar) {
        this.f254093d = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar = this.f254093d;
        mVar.getClass();
        long j16 = r4.G().getLong("battery-accstats-lastreportms", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j17 = jCurrentTimeMillis - j16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.AccStats", "#checkReport, deltaMs=" + j17, null);
        mVar.ma(new i(mVar));
        if (j17 >= m.f254137f * 3600000) {
            if (j16 != 0) {
                mVar.ma(new k(mVar, j17));
            }
            r4.G().putLong("battery-accstats-lastreportms", jCurrentTimeMillis);
        }
        mVar.ma(new j(mVar));
    }
}
