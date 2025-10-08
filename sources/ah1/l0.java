package ah1;

import com.tencent.mm.sdk.platformtools.m2;
import nt0.n8;

/* loaded from: classes7.dex */
public final class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f3415d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f3416e;

    public l0(a1 a1Var, long j16) {
        this.f3415d = a1Var;
        this.f3416e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n8.e().g(new q53.i(rg0.j1.b().f345553k, 1, new yg1.b(new k0(com.tencent.mm.plugin.backup.roambackup.q0.f87256a.i(true), this.f3415d, this.f3416e))));
        m2.j("AutoBindHelper", "post NetSceneGetOnlineInfo into NetSceneQueue", null);
    }
}
