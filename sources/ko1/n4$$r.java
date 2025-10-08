package ko1;

import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingOldUI;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public final /* synthetic */ class n4$$r implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ CleanChattingOldUI f292312d;

    public /* synthetic */ n4$$r(CleanChattingOldUI cleanChattingOldUI) {
        this.f292312d = cleanChattingOldUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long[] jArr = CleanChattingOldUI.C;
        CleanChattingOldUI cleanChattingOldUI = this.f292312d;
        long[] jArrK6 = cleanChattingOldUI.K6();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long[] jArr2 = new long[3];
        Map mapA = i.a(new int[][]{null, xl1.h.M, xl1.h.Q, xl1.h.W, xl1.h.f424674y0}, 0, jArrK6[0], jArrK6[1], false, jArr2, null);
        if (mapA == null) {
            mapA = Collections.emptyMap();
        } else {
            vl1.x.q(5, System.currentTimeMillis() - jCurrentTimeMillis, Long.valueOf(jArr2[0] + jArr2[1]), Long.valueOf(jArr2[0]), Long.valueOf(jArr2[2]), Long.valueOf(((HashMap) mapA).size()));
        }
        cleanChattingOldUI.f90355s = mapA;
        cleanChattingOldUI.N6();
    }
}
