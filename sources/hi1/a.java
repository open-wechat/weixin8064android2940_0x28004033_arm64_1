package hi1;

import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: a */
    public long f261744a = -1;

    /* renamed from: b */
    public List f261745b;

    public void a(int i16) {
        int i17;
        List list = this.f261745b;
        int i18 = 0;
        String str = (list == null || list.isEmpty()) ? null : ((BallInfo) this.f261745b.get(0)).M.f87680p;
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb6 = new StringBuilder();
        List list2 = this.f261745b;
        if (list2 != null) {
            int size = list2.size();
            i17 = 0;
            while (i18 < size) {
                int i19 = ((BallInfo) this.f261745b.get(i18)).H;
                if (i19 == 8 || i19 == 4) {
                    i19 = 4;
                }
                i17 |= i19;
                if (i18 != 0) {
                    sb6.append(";");
                }
                sb6.append(((BallInfo) this.f261745b.get(i18)).M.f87679o);
                i18++;
            }
            i18 = size;
        } else {
            i17 = 0;
        }
        g0.INSTANCE.kvStat(17603, String.format("%s,%d,%d,%d,%d,%d,%s", str, Long.valueOf(this.f261744a), Long.valueOf(jCurrentTimeMillis), Integer.valueOf(i16), Integer.valueOf(i18), Integer.valueOf(i17), sb6.toString()));
        this.f261744a = -1L;
    }
}
