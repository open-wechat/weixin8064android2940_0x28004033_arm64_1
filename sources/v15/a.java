package v15;

import android.os.Bundle;
import android.os.Debug;
import android.os.Process;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.ipcinvoker.j;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import f4.d;
import java.util.ArrayList;
import java.util.Iterator;
import rd5.t0;

/* loaded from: classes6.dex */
public class a implements j {

    /* renamed from: d, reason: collision with root package name */
    public static boolean f377899d;

    public static void a(final int i16, String str, int i17, int i18, int i19) {
        if (f377899d) {
            m2.j("MicroMsg.SamplingTraceDumpTask", "Already tracing.", null);
            return;
        }
        Debug.startMethodTracingSampling(str, i17, i18);
        f377899d = true;
        if (i19 >= 1000) {
            t0 t0Var = (t0) t0.f344539d;
            t0Var.getClass();
            t0Var.t(new Runnable() { // from class: v15.a$$a
                @Override // java.lang.Runnable
                public final void run() {
                    a.b(i16);
                }
            }, i19, null);
        }
    }

    public static void b(int i16) {
        if (i16 == Process.myPid()) {
            f377899d = false;
            Debug.stopMethodTracing();
            return;
        }
        Iterator it = ((ArrayList) zg.c.n(a3.f181960a)).iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            if (((Integer) dVar.f225778a).intValue() == i16) {
                String str = (String) dVar.f225779b;
                Bundle bundle = new Bundle();
                bundle.putBoolean("stopTrace", true);
                d0.d(str, bundle, a.class, new a$$b());
                return;
            }
        }
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        Bundle bundle = (Bundle) obj;
        if (bundle.getBoolean("stopTrace", false)) {
            f377899d = false;
            Debug.stopMethodTracing();
        } else {
            a(Process.myPid(), bundle.getString("tracePath", null), bundle.getInt("bufferSize", 8388608), bundle.getInt("intervalUs", 10), bundle.getInt("durationMs", -1));
        }
        rVar.a(IPCVoid.f64407d);
    }
}
