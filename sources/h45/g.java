package h45;

import com.tencent.mm.plugin.report.service.g0;

/* loaded from: classes11.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f259076d;

    public g(i iVar) {
        this.f259076d = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f259076d.f259079e.a(c.Finished);
        g0.INSTANCE.idkeyStat(583L, 1L, 1L, false);
    }
}
