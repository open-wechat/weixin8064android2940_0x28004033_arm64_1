package t32;

/* loaded from: classes9.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f360491d;

    public q(r rVar) {
        this.f360491d = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r rVar = this.f360491d;
        rVar.toString();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23049, rVar.f360494a, rVar.f360495b, Long.valueOf(rVar.f360496c), rVar.f360497d, Long.valueOf(rVar.f360498e));
    }
}
