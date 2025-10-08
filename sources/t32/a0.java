package t32;

import java.util.HashMap;
import java.util.List;

/* loaded from: classes9.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f360379d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f360380e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f360381f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(b0 b0Var, List list, boolean z16) {
        super(0);
        this.f360379d = b0Var;
        this.f360380e = list;
        this.f360381f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        b0 b0Var = this.f360379d;
        int itemCount = b0Var.getItemCount();
        List<t> list = this.f360380e;
        for (t tVar : list) {
            HashMap map = b0Var.f360395o;
            if (!map.containsKey(tVar.field_sessionId)) {
                String field_sessionId = tVar.field_sessionId;
                kotlin.jvm.internal.o.f(field_sessionId, "field_sessionId");
                map.put(field_sessionId, tVar);
                b0Var.f360394n.add(tVar);
            }
        }
        if (this.f360381f) {
            b0Var.notifyDataSetChanged();
        } else {
            b0Var.q(itemCount, list.size());
        }
        return oh5.f0.f319900a;
    }
}
