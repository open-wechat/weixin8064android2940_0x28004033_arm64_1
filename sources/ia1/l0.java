package ia1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes8.dex */
public class l0 extends TimerTask {

    /* renamed from: d */
    public final /* synthetic */ a81.k f268785d;

    /* renamed from: e */
    public final /* synthetic */ a81.h f268786e;

    /* renamed from: f */
    public final /* synthetic */ Timer f268787f;

    /* renamed from: g */
    public final /* synthetic */ q0 f268788g;

    public l0(q0 q0Var, a81.k kVar, a81.h hVar, Timer timer) {
        this.f268788g = q0Var;
        this.f268785d = kVar;
        this.f268786e = hVar;
        this.f268787f = timer;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        m2.e("MicroMsg.AppBrandNetworkWebSocket", "connect response time out", null);
        a81.k kVar = this.f268785d;
        kVar.close();
        this.f268788g.i(kVar);
        ((u51.o) this.f268786e).c("connect response time out");
        cancel();
        this.f268787f.cancel();
    }
}
