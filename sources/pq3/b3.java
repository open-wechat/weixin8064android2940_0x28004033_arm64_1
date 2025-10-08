package pq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.vfs.w6;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.c40;
import wq4.wa6;

/* loaded from: classes4.dex */
public final class b3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c40 f329901d;

    public b3(c40 c40Var) {
        this.f329901d = c40Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object next;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.SnsFinderPostManager$saveFinderPostData$1");
        LinkedList tracks = this.f329901d.f396126d;
        kotlin.jvm.internal.o.f(tracks, "tracks");
        Iterator it = tracks.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((wa6) next).f413245e == 2) {
                    break;
                }
            }
        }
        wa6 wa6Var = (wa6) next;
        if (wa6Var == null) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.SnsFinderPostManager$saveFinderPostData$1");
            return;
        }
        String strD = kk3.h.d(kk3.h.f290933a, null, null, 3, null);
        w6.c(wa6Var.f413244d, strD);
        wa6Var.f413244d = strD;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFinderPostManager", "compositionInfo copy finish", null);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.SnsFinderPostManager$saveFinderPostData$1");
    }
}
