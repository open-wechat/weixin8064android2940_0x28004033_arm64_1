package ca1;

import android.util.Log;
import com.tencent.wcdb.core.Database;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public class f2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j2 f21147d;

    public f2(j2 j2Var) {
        this.f21147d = j2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        j2 j2Var = this.f21147d;
        synchronized (j2Var) {
            if (j2Var.f21172e.get()) {
                return;
            }
            if (((ConcurrentHashMap) j2Var.f21171d).size() <= 0) {
                return;
            }
            Iterator it = ((ConcurrentHashMap) j2Var.f21171d).values().iterator();
            boolean z16 = false;
            long jMin = Database.DictDefaultMatchValue;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e2 e2Var = (e2) it.next();
                if (e2Var.b()) {
                    jMin = 0;
                    z16 = true;
                    break;
                } else {
                    int i16 = e2Var.f21136c;
                    if (i16 >= 0) {
                        jMin = Math.min(i16, jMin);
                        z16 = true;
                    }
                }
            }
            if (z16) {
                int iAddAndGet = j2Var.f21173f.addAndGet(1);
                Log.getStackTraceString(new Throwable());
                rd5.t0 t0Var = (rd5.t0) rd5.t0.f344539d;
                t0Var.getClass();
                t0Var.w(new g2(j2Var, iAddAndGet), jMin * 1000, "MicroMsg.WxaUpdateableMsgService");
            }
        }
    }
}
