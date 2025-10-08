package qc5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes11.dex */
public class g implements b {

    /* renamed from: a, reason: collision with root package name */
    public final List f335540a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final Pattern f335541b = Pattern.compile("^/system/xbin/ku\\.sud$|^daemonsu:|^k_worker/[1-9]\\d*:[1-9]\\d*$|^kr_worker/[1-9]\\d*:[1-9]\\d*$|^km_worker/[1-9]\\d*:[1-9]\\d*$|^tworker/[1-9]\\d*:[1-9]\\d*$|^tu_worker/[1-9]\\d*:[1-9]\\d*$|^tq_worker/[1-9]\\d*:[1-9]\\d*$|^kworker/[1-9]\\d{2}$|^permmgrd$|^360sguard$|^/data/data/[\\w\\-\\.]+/");

    @Override // qc5.b
    public void a(rc5.d dVar) {
        if (dVar.f344357c == 0 && dVar.f344356b == 1) {
            ((ArrayList) this.f335540a).add(dVar);
        }
    }

    @Override // qc5.b
    public boolean b() {
        Iterator it = ((ArrayList) this.f335540a).iterator();
        while (it.hasNext()) {
            rc5.d dVar = (rc5.d) it.next();
            vc5.g.c("RiskScanner", "SingleProcessAnalyzer : " + dVar.toString());
            String str = dVar.f344358d;
            if (str != null && this.f335541b.matcher(str).find()) {
                vc5.g.b("SingleProcessAnalyzer match : " + dVar.toString());
                return true;
            }
        }
        return false;
    }
}
