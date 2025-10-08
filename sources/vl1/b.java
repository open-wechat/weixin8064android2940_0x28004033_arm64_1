package vl1;

import android.os.Process;
import com.tencent.mm.feature.performance.p4;
import io1.g1;

/* loaded from: classes10.dex */
public final class b implements Runnable {

    /* renamed from: d */
    public static final b f384213d = new b();

    @Override // java.lang.Runnable
    public final void run() {
        x xVar = x.f384279a;
        ((p4) x.b(xVar)).b(5);
        int iMyTid = Process.myTid();
        x.a(xVar).add(Integer.valueOf(iMyTid));
        try {
            new g1(21).run();
        } finally {
            x.a(xVar).remove(Integer.valueOf(iMyTid));
            ((p4) x.b(xVar)).a(5);
        }
    }
}
