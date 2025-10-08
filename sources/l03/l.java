package l03;

import com.tencent.mm.plugin.appbrand.media.record.l0;
import com.tencent.mm.plugin.report.service.g0;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class l implements l0 {
    @Override // com.tencent.mm.plugin.appbrand.media.record.l0
    public void b(ArrayList arrayList, boolean z16) {
        g0.INSTANCE.j(arrayList, z16, false);
    }

    @Override // com.tencent.mm.plugin.appbrand.media.record.l0
    public void idkeyStat(long j16, long j17, long j18, boolean z16) {
        g0.INSTANCE.idkeyStat(j16, j17, j18, z16);
    }
}
