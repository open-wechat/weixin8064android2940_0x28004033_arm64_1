package ji1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f280174d;

    public e(long j16) {
        this.f280174d = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d dVar = i.f280182a;
        boolean z16 = false;
        if (dVar != null && dVar.f280171a == this.f280174d) {
            z16 = true;
        }
        if (z16) {
            m2.j("MicroMsg.FloatBallCollapseHelper", "checkAutoCollapseInner autoCollapseTask done.", null);
            i.f280182a = null;
        }
    }
}
