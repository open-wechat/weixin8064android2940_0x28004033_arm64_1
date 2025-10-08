package ne;

import android.util.Log;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.skyline.SkylineLogic;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f310598d;

    public k(long j16) {
        this.f310598d = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ke.d1 d1Var = ke.d1.f288582a;
        long j16 = this.f310598d;
        synchronized (d1Var) {
            m2.j("SkylineManager", "release " + j16, null);
            HashMap map = ke.d1.f288583b;
            ke.b1 b1Var = (ke.b1) map.get(Long.valueOf(j16));
            if (b1Var == null) {
                m2.e("SkylineManager", "release runtimePtr:" + j16 + " fail stack:" + Log.getStackTraceString(new Throwable()), null);
                return;
            }
            map.remove(Long.valueOf(j16));
            Iterator it = b1Var.f288568f.iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                int i16 = b1Var.f288567e;
                if (num == null || num.intValue() != i16) {
                    m2.j("SkylineManager", "release destroyFlutter id:" + num.intValue(), null);
                    SkylineLogic.destroyFlutterEngine(num.intValue());
                }
            }
            m2.j("SkylineManager", "release destroyFirstFlutter id:" + b1Var.f288567e, null);
            SkylineLogic.destroyFlutterEngine(b1Var.f288567e);
        }
    }
}
