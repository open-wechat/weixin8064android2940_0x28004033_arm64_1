package a81;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Timer;
import java.util.TimerTask;
import u51.o;

/* loaded from: classes8.dex */
public class b extends TimerTask {

    /* renamed from: d */
    public final /* synthetic */ k f1547d;

    /* renamed from: e */
    public final /* synthetic */ h f1548e;

    /* renamed from: f */
    public final /* synthetic */ Timer f1549f;

    /* renamed from: g */
    public final /* synthetic */ c f1550g;

    public b(c cVar, k kVar, h hVar, Timer timer) {
        this.f1550g = cVar;
        this.f1547d = kVar;
        this.f1548e = hVar;
        this.f1549f = timer;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        k kVar = this.f1547d;
        m2.e("MicroMsg.AppBrandNetworkWcWssSocket", "connect response time out taskid:%s", kVar.getTaskId());
        ((o) this.f1548e).c("connect response time out");
        kVar.close();
        this.f1550g.h(kVar);
        cancel();
        this.f1549f.cancel();
    }
}
