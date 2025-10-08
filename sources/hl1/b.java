package hl1;

import com.tencent.mm.network.h2;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.d2;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class b extends jl1.c {

    /* renamed from: a */
    public final /* synthetic */ gl1.b f263147a;

    /* renamed from: b */
    public final /* synthetic */ gl1.a f263148b;

    public b(gl1.b bVar, gl1.a aVar) {
        this.f263147a = bVar;
        this.f263148b = aVar;
    }

    @Override // jl1.b
    public boolean b(Object obj, int i16, HashMap headers) {
        h2 connection = (h2) obj;
        o.g(connection, "connection");
        o.g(headers, "headers");
        gl1.b bVar = this.f263147a;
        bVar.f254257b.l().putAll(headers);
        boolean zC = d.f263151a.c(bVar.f254256a, bVar.f254257b, bVar.f254258c, i16);
        ((d2) this.f263148b).a(zC, i16, headers);
        return zC;
    }

    @Override // jl1.b
    public void c(Object obj) {
        h2 connection = (h2) obj;
        o.g(connection, "connection");
        Map map = this.f263147a.f254259d;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (((CharSequence) entry.getKey()).length() > 0) {
                    entry.getKey();
                    entry.getValue();
                    connection.e((String) entry.getKey(), (String) entry.getValue());
                }
            }
        }
    }
}
