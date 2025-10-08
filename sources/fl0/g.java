package fl0;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public final class g extends yg.o2 {

    /* renamed from: e */
    public final /* synthetic */ j f231059e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(j jVar, j jVar2) {
        super(jVar, jVar2);
        this.f231059e = jVar;
    }

    @Override // yg.o2
    public yg.d3 a() {
        j jVar = new j();
        u uVar = w.f231217h;
        yg.d3 end = this.f436475b;
        kotlin.jvm.internal.o.f(end, "end");
        j jVar2 = this.f231059e;
        uVar.b(jVar2, (w) end, jVar);
        for (Map.Entry entry : ((j) end).d().entrySet()) {
            Object obj = jVar2.d().get(entry.getKey());
            long j16 = 0;
            if (obj == null) {
                obj = 0L;
            }
            long jLongValue = ((Number) obj).longValue();
            LinkedHashMap linkedHashMapD = jVar.d();
            Object key = entry.getKey();
            long jLongValue2 = ((Number) entry.getValue()).longValue() - jLongValue;
            if (jLongValue2 >= 0) {
                j16 = jLongValue2;
            }
            linkedHashMapD.put(key, Long.valueOf(j16));
        }
        jVar.e();
        return jVar;
    }
}
