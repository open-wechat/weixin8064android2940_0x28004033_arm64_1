package oa4;

import com.tencent.mm.plugin.hp.util.TinkerSyncResponse;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import eu.m0;
import rd5.t0;

/* loaded from: classes9.dex */
public final class n implements m0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TinkerSyncResponse f317571a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f317572b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r6 f317573c;

    public n(TinkerSyncResponse tinkerSyncResponse, long j16, r6 r6Var) {
        this.f317571a = tinkerSyncResponse;
        this.f317572b = j16;
        this.f317573c = r6Var;
    }

    @Override // eu.m0
    public void a(int i16) throws Throwable {
        if (i16 == 0) {
            new ky2.i(vj0.a.f383343c, this.f317571a.f133949r).d(System.currentTimeMillis() - this.f317572b);
            x xVar = x.f317587a;
            String strO = this.f317573c.o();
            kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
            xVar.a(strO, this.f317571a);
        } else {
            x xVar2 = x.f317587a;
            m2.e("MicroMsg.Updater.ManualUpdaterProcessor", "TCPFile Fail:" + i16, null);
        }
        x xVar3 = x.f317587a;
        ((t0) t0.f344539d).g(h.f317562d);
    }
}
