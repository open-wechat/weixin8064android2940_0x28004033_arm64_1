package ia1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes8.dex */
public class m0 extends TimerTask {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a81.k f268792d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a81.h f268793e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Timer f268794f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q0 f268795g;

    public m0(q0 q0Var, a81.k kVar, a81.h hVar, Timer timer) {
        this.f268795g = q0Var;
        this.f268792d = kVar;
        this.f268793e = hVar;
        this.f268794f = timer;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        m2.e("MicroMsg.AppBrandNetworkWebSocket", "connect response time out", null);
        a81.k kVar = this.f268792d;
        kVar.close();
        this.f268795g.i(kVar);
        ((u51.o) this.f268793e).c("connect response time out");
        cancel();
        this.f268794f.cancel();
    }
}
