package og;

import android.os.SystemClock;

/* loaded from: classes8.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f f319436d;

    public e(f fVar) {
        this.f319436d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        StringBuilder sb6 = new StringBuilder("task run manualFinish = ");
        f fVar = this.f319436d;
        sb6.append(fVar.f319441e);
        hg.i.b("MicroMsg.SDK.SyncTask", sb6.toString(), new Object[0]);
        if (fVar.f319441e) {
            fVar.a();
        } else {
            fVar.a();
            fVar.b(null);
        }
        fVar.f319440d = SystemClock.elapsedRealtime() - fVar.f319439c;
    }
}
