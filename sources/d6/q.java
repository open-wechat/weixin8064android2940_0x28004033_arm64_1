package d6;

import android.content.Context;
import androidx.work.ListenableWorker;
import java.util.UUID;
import t5.a0;

/* loaded from: classes11.dex */
public class q implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e6.m f208264d;

    /* renamed from: e */
    public final /* synthetic */ r f208265e;

    public q(r rVar, e6.m mVar) {
        this.f208265e = rVar;
        this.f208264d = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        r rVar = this.f208265e;
        try {
            t5.o oVar = (t5.o) this.f208264d.get();
            if (oVar == null) {
                throw new IllegalStateException(String.format("Worker was marked important (%s) but did not provide ForegroundInfo", rVar.f208269f.f19744c));
            }
            a0.c().a(r.f208266m, String.format("Updating notification for %s", rVar.f208269f.f19744c), new Throwable[0]);
            ListenableWorker listenableWorker = rVar.f208270g;
            listenableWorker.f8144h = true;
            e6.m mVar = rVar.f208267d;
            t5.p pVar = rVar.f208271h;
            Context context = rVar.f208268e;
            UUID uuid = listenableWorker.f8141e.f8147a;
            t tVar = (t) pVar;
            tVar.getClass();
            e6.m mVar2 = new e6.m();
            ((f6.c) tVar.f208278a).a(new s(tVar, mVar2, uuid, oVar, context));
            mVar.k(mVar2);
        } catch (Throwable th6) {
            rVar.f208267d.j(th6);
        }
    }
}
