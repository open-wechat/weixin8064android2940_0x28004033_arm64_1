package xu4;

import android.os.Environment;
import android.os.StatFs;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes10.dex */
public class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f427828d;

    /* renamed from: e */
    public final /* synthetic */ l f427829e;

    public k(l lVar, String str) {
        this.f427829e = lVar;
        this.f427828d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jG = this.f427829e.f427830d.g();
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            StatFs statFs2 = new StatFs(vj0.b.f0());
            long jF = this.f427829e.f427830d.f() - jG;
            long availableBytes = statFs.getAvailableBytes();
            long availableBytes2 = statFs2.getAvailableBytes();
            long jF2 = this.f427829e.f427830d.f();
            ql3.f fVar = ql3.f.INSTANCE;
            fVar.c(25824, this.f427828d, this.f427829e.f427830d.j(), Long.valueOf(jF2), Long.valueOf(Math.min(availableBytes, availableBytes2)), Long.valueOf(jG), "s-before", 0, Long.valueOf(jF), 0, 0, 0, 0, 0);
            m2.j("MicroMsg.MMDataBase", "start vacuum, dbPath = " + this.f427829e.f427830d.j(), null);
            de5.c cVarJ = ((t0) t0.f344539d).j(new j(this, jF2, availableBytes, availableBytes2, jG, jF), 2700000L);
            if (jG <= 209715200) {
                fVar.c(25824, this.f427828d, this.f427829e.f427830d.j(), Long.valueOf(jF2), Long.valueOf(Math.min(availableBytes, availableBytes2)), Long.valueOf(jG), "s-check-return", 0, Long.valueOf(jF), 0, 0, 0, 0, 0);
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            f.f427807p = true;
            boolean zX = this.f427829e.f427830d.x();
            f.f427807p = false;
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            cVarJ.cancel(true);
            m2.j("MicroMsg.MMDataBase", "vacuum finished, duration = " + jCurrentTimeMillis2, null);
            long jF3 = this.f427829e.f427830d.f();
            StringBuilder sb6 = new StringBuilder("vacuum finished, dbFileSizeAfterVacuum = ");
            sb6.append(jF3);
            sb6.append(", trimmedSize = ");
            long j16 = jF2 - jF3;
            sb6.append(j16);
            m2.j("MicroMsg.MMDataBase", sb6.toString(), null);
            long j17 = jCurrentTimeMillis2 != 0 ? jF / jCurrentTimeMillis2 : 0L;
            fVar.c(25824, this.f427828d, this.f427829e.f427830d.j(), Long.valueOf(jF2), Long.valueOf(Math.min(availableBytes, availableBytes2)), Long.valueOf(jG), "s-" + zX, Long.valueOf(jF3), Long.valueOf(jF), Long.valueOf(j16), Long.valueOf(jCurrentTimeMillis2), 0, 1, Long.valueOf(j17));
        } catch (Throwable th6) {
            m2.e("MicroMsg.MMDataBase", "sf or sdsf is null : " + th6.getMessage(), null);
        }
    }
}
