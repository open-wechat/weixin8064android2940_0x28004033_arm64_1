package au0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public final class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f9245d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f9246e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Throwable f9247f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f9248g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f9249h;

    public s(boolean z16, long j16, Throwable th6, int i16, int i17) {
        this.f9245d = z16;
        this.f9246e = j16;
        this.f9247f = th6;
        this.f9248g = i16;
        this.f9249h = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.s("MicroMsg.NetSceneQueueTracker", "NetSceneInspect jam report task - run: jam=" + this.f9245d + ", durationMs=" + TimeUnit.MILLISECONDS.toMinutes(this.f9246e) + "min", null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("durationMs", Long.valueOf(this.f9246e));
        ((kl0.k0) ((j0) bv4.n0.c(j0.class))).aa(linkedHashMap);
        Throwable th6 = this.f9247f;
        String[] strArr = new String[4];
        boolean z16 = false;
        strArr[0] = "jam";
        strArr[1] = this.f9245d ? "1" : "0";
        strArr[2] = String.valueOf(this.f9248g);
        strArr[3] = String.valueOf(this.f9249h);
        zn.a.a(10001, "errNetScene", th6, linkedHashMap, strArr);
        oh5.l lVar = x.f9262c;
        if (lVar != null && ((Boolean) lVar.f319907d).booleanValue()) {
            z16 = true;
        }
        if (z16) {
            m2.s("MicroMsg.NetSceneQueueTracker", "NetSceneInspect jam restore checking task - post", null);
            ((rd5.t0) rd5.t0.f344539d).k(r.f9243d, 600000L, "MicroMsg.NetSceneQueueTracker.JammingRestore");
        }
    }
}
