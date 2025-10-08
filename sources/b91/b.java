package b91;

import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import java.util.LinkedList;
import oh5.f0;

/* loaded from: classes8.dex */
public final class b extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ c f13177d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar) {
        super(1);
        this.f13177d = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        LinkedList<ql3.a> linkedList;
        QualitySession it = (QualitySession) obj;
        kotlin.jvm.internal.o.g(it, "it");
        c cVar = this.f13177d;
        synchronized (cVar.f13180b) {
            linkedList = new LinkedList(cVar.f13180b);
            cVar.f13180b.clear();
        }
        for (ql3.a aVar : linkedList) {
            kotlin.jvm.internal.o.g(aVar, "<this>");
            aVar.k();
        }
        return f0.f319900a;
    }
}
