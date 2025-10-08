package v44;

import com.tencent.mm.sdk.platformtools.m2;
import ht4.u0;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.jvm.internal.h0;
import oh5.f0;
import ph5.n0;

/* loaded from: classes9.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f378292d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f378293e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f378294f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(u0 u0Var, h hVar, h0 h0Var) {
        super(0);
        this.f378292d = u0Var;
        this.f378293e = hVar;
        this.f378294f = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("[onConversationStorageChange] eventData.eventId = ");
        u0 u0Var = this.f378292d;
        sb6.append(u0Var.f264843b);
        sb6.append(',');
        m2.j("MicroMsg.TextStatus.TextStatusConversationAdapter", sb6.toString(), null);
        int i16 = u0Var.f264843b;
        h0 h0Var = this.f378294f;
        h hVar = this.f378293e;
        if (i16 == 1 || i16 == 2) {
            h.y(hVar, (y44.a) h0Var.f292782d);
        } else if (i16 == 5) {
            y44.a aVar = (y44.a) h0Var.f292782d;
            HashMap map = hVar.f378307f;
            y44.a aVar2 = (y44.a) map.get(aVar.field_sessionId);
            LinkedList linkedList = hVar.f378306e;
            int iA0 = n0.a0(linkedList, aVar2);
            aVar.y0();
            if (iA0 >= 0 && iA0 < linkedList.size()) {
                linkedList.set(iA0, aVar);
                String field_sessionId = aVar.field_sessionId;
                kotlin.jvm.internal.o.f(field_sessionId, "field_sessionId");
                map.put(field_sessionId, aVar);
                if (iA0 >= 0 && iA0 < linkedList.size()) {
                    hVar.notifyItemChanged(iA0);
                }
            }
        } else if (i16 == 6) {
            y44.a aVar3 = (y44.a) h0Var.f292782d;
            HashMap map2 = hVar.f378307f;
            y44.a aVar4 = (y44.a) map2.get(aVar3.field_sessionId);
            LinkedList linkedList2 = hVar.f378306e;
            int iA02 = n0.a0(linkedList2, aVar4);
            if (iA02 >= 0 && iA02 < linkedList2.size()) {
                linkedList2.remove(iA02);
                map2.remove(aVar3.field_sessionId);
                hVar.notifyItemRemoved(iA02);
            }
        } else if (i16 == 7) {
            h.y(hVar, (y44.a) h0Var.f292782d);
        }
        return f0.f319900a;
    }
}
