package v44;

import java.util.HashMap;
import java.util.List;
import oh5.f0;

/* loaded from: classes9.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f378304d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f378305e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, List list) {
        super(0);
        this.f378304d = hVar;
        this.f378305e = list;
    }

    @Override // di5.a
    public Object invoke() {
        h hVar = this.f378304d;
        int itemCount = hVar.getItemCount();
        List<y44.a> list = this.f378305e;
        for (y44.a aVar : list) {
            HashMap map = hVar.f378307f;
            String field_sessionId = aVar.field_sessionId;
            kotlin.jvm.internal.o.f(field_sessionId, "field_sessionId");
            map.put(field_sessionId, aVar);
        }
        hVar.f378306e.addAll(list);
        hVar.notifyItemRangeInserted(itemCount, list.size());
        return f0.f319900a;
    }
}
