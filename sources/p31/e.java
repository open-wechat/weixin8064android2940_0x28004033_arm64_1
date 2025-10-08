package p31;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f323991d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f323992e;

    public e(f fVar, t0 t0Var) {
        this.f323992e = fVar;
        this.f323991d = t0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.BaseGameRecord.HardwareMgrImp", "hy: stopRecord, stop callback", null);
        this.f323992e.f323995c.clear();
        this.f323991d.a(0, 0, "ok", "");
    }
}
