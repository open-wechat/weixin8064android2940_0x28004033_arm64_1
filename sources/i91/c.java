package i91;

import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class c extends he.c {
    public final void b(QualitySession qualitySession) {
        o.g(qualitySession, "qualitySession");
        Iterator it = this.f260739a.entrySet().iterator();
        while (it.hasNext()) {
            he.b bVar = (he.b) ((Map.Entry) it.next()).getValue();
            if (bVar.f260734a != null) {
                try {
                    ((a) bVar).d(qualitySession);
                } catch (Exception e16) {
                    m2.e("MicroMsg.AppBrand.AppBrandParallelTaskCollection", "reportAll:report #" + bVar.b() + " task fail %s", e16.getMessage());
                }
            }
        }
    }
}
