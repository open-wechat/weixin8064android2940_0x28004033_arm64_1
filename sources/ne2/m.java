package ne2;

import java.util.LinkedHashMap;
import oh5.f0;

/* loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f310766d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(p pVar) {
        super(2);
        this.f310766d = pVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String giftId = (String) obj;
        long jLongValue = ((Number) obj2).longValue();
        kotlin.jvm.internal.o.g(giftId, "giftId");
        p pVar = this.f310766d;
        pVar.u();
        LinkedHashMap linkedHashMap = pVar.f310778r;
        me2.a aVar = (me2.a) linkedHashMap.get(giftId);
        if (aVar != null) {
            aVar.f304442b = jLongValue;
        }
        i iVar = (i) pVar.f310779s.get(giftId);
        if (iVar != null) {
            iVar.a((me2.a) linkedHashMap.get(giftId));
        }
        pVar.z();
        return f0.f319900a;
    }
}
