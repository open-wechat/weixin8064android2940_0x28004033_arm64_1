package h45;

import com.tencent.mm.plugin.report.service.g0;

/* loaded from: classes11.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f259077d;

    public h(i iVar) {
        this.f259077d = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f259077d.f259079e.a(c.Failed);
        g0.INSTANCE.idkeyStat(583L, 4L, 1L, false);
    }
}
