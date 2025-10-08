package b31;

import com.tencent.mm.plugin.report.service.g0;

/* loaded from: classes8.dex */
public class b implements jh0.j {
    public b(a aVar) {
    }

    @Override // jh0.j
    public void idKeyReport(int i16, int i17, int i18) {
        g0.INSTANCE.B(i16, i17, i18);
    }

    @Override // jh0.j
    public void kvReport(int i16, String str) {
        g0.INSTANCE.kvStat(i16, str);
    }
}
