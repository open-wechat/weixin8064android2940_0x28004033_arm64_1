package fl0;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public final class m extends yg.o2 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f231113e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(p pVar, p pVar2) {
        super(pVar, pVar2);
        this.f231113e = pVar;
    }

    @Override // yg.o2
    public yg.d3 a() {
        p pVar = new p();
        b0 b0Var = h0.f231064k;
        yg.d3 end = this.f436475b;
        kotlin.jvm.internal.o.f(end, "end");
        p pVar2 = this.f231113e;
        b0Var.b(pVar2, (h0) end, pVar);
        for (Map.Entry entry : ((p) end).e().entrySet()) {
            Object obj = pVar2.e().get(entry.getKey());
            long j16 = 0;
            if (obj == null) {
                obj = 0L;
            }
            long jLongValue = ((Number) obj).longValue();
            LinkedHashMap linkedHashMapE = pVar.e();
            Object key = entry.getKey();
            long jLongValue2 = ((Number) entry.getValue()).longValue() - jLongValue;
            if (jLongValue2 >= 0) {
                j16 = jLongValue2;
            }
            linkedHashMapE.put(key, Long.valueOf(j16));
        }
        pVar.f();
        return pVar;
    }
}
