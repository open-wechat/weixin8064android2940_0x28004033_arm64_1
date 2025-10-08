package kl1;

import com.tencent.mm.ipcinvoker.wx_extension.v;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.n2;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.p2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentSkipListSet;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.l;
import ph5.d0;
import wq4.kz2;
import wq4.nz2;
import wq4.oz2;
import wq4.qz2;

/* loaded from: classes6.dex */
public final class d implements v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f291313a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ oz2 f291314b;

    public d(a aVar, oz2 oz2Var) {
        this.f291313a = aVar;
        this.f291314b = oz2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, o oVar) {
        oz2 req = this.f291314b;
        a aVar = this.f291313a;
        if (aVar != null) {
            com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
            qz2 qz2Var = fVar instanceof qz2 ? (qz2) fVar : null;
            n2 n2Var = (n2) aVar;
            kotlin.jvm.internal.o.g(req, "req");
            if (i16 != 0 && i17 != 0) {
                m2.e("MicroMsg.WebPrefetcher", "sendGetA8KeyLiteRequest:" + i16 + ", " + i17 + ", " + str, null);
            } else if (qz2Var != null) {
                long j16 = n2Var.f89014a;
                HashMap map = n2Var.f89015b;
                m2.j("MicroMsg.WebPrefetcher", "GetA8KeyLiteResponse: " + qz2Var.f408594h.size(), null);
                String str2 = z.f182616a;
                p2 p2Var = p2.f89035a;
                LinkedList<kz2> DomainInfos = qz2Var.f408593g;
                kotlin.jvm.internal.o.f(DomainInfos, "DomainInfos");
                for (kz2 kz2Var : DomainInfos) {
                    String str3 = kz2Var.f403620d;
                    if (str3 != null) {
                        kz2Var.f403623g = System.currentTimeMillis();
                        ((r4) p2.f89036b.i()).D(com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.g(str3, false, 2, null), kz2Var.toByteArray());
                        m2.j("MicroMsg.WebPrefetcher", "save preauth domain:" + str3 + ' ' + kz2Var.f403621e + ' ' + kz2Var.f403622f, null);
                    }
                }
                l.d(h2.f293122d, null, null, new com.tencent.mm.plugin.brandservice.ui.timeline.preload.m2(qz2Var, j16, req, map, null), 3, null);
            }
        }
        try {
            ConcurrentSkipListSet concurrentSkipListSet = f.f291319c;
            LinkedList ReqInfo = req.f406913n;
            kotlin.jvm.internal.o.f(ReqInfo, "ReqInfo");
            ArrayList arrayList = new ArrayList(d0.q(ReqInfo, 10));
            Iterator it = ReqInfo.iterator();
            while (it.hasNext()) {
                arrayList.add(((nz2) it.next()).f406145e);
            }
            concurrentSkipListSet.removeAll(arrayList);
        } catch (Exception e16) {
            m2.e("MicroMsg.WebPrefetcherPreAuther", "[TRACE_PREFETCH-preAuth] Concurrent Remove Exception: " + e16.getMessage(), null);
        }
    }
}
