package l03;

import com.tencent.mm.plugin.appbrand.media.record.record_imp.RecordParam;

/* loaded from: classes12.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordParam f295029d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f295030e;

    public q(v vVar, RecordParam recordParam) {
        this.f295030e = vVar;
        this.f295029d = recordParam;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f295030e.f295044c) {
            v vVar = this.f295030e;
            vVar.f295045d = this.f295029d;
            v.c(vVar);
        }
    }
}
