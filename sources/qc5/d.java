package qc5;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public class d implements b {

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f335538a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    public final List f335539b = new ArrayList();

    @Override // qc5.b
    public void a(rc5.d dVar) {
        if (dVar.f344357c != 0) {
            return;
        }
        int i16 = dVar.f344356b;
        String str = dVar.f344358d;
        if (i16 == 1 && !"/sbin/adbd".equals(str)) {
            vc5.g.c("RiskScanner", "ProcessRelationAnalyzer parent : " + dVar.toString());
            this.f335538a.add(Integer.valueOf(dVar.f344355a));
            return;
        }
        if (i16 > 1 && "sh".equals(str) && "/system/bin/sh".equals(str)) {
            vc5.g.c("RiskScanner", "ProcessRelationAnalyzer child : " + dVar.toString());
            ((ArrayList) this.f335539b).add(dVar);
        }
    }

    @Override // qc5.b
    public boolean b() {
        Iterator it = ((ArrayList) this.f335539b).iterator();
        while (it.hasNext()) {
            rc5.d dVar = (rc5.d) it.next();
            if (this.f335538a.contains(Integer.valueOf(dVar.f344356b))) {
                vc5.g.b("ProcessRelationAnalyzer match : " + dVar.toString());
                return true;
            }
        }
        return false;
    }
}
