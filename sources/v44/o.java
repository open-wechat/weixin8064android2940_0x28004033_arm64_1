package v44;

import ht4.u0;
import java.util.Iterator;
import java.util.LinkedList;
import oh5.f0;
import ph5.c0;

/* loaded from: classes9.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ u0 f378323d;

    /* renamed from: e */
    public final /* synthetic */ s f378324e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(u0 u0Var, s sVar) {
        super(0);
        this.f378323d = u0Var;
        this.f378324e = sVar;
    }

    @Override // di5.a
    public Object invoke() {
        Object obj = this.f378323d.f264845d;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.conversation.data.TextStatusConversation");
        y44.a aVar = (y44.a) obj;
        s sVar = this.f378324e;
        LinkedList linkedList = sVar.f378330e;
        kotlin.jvm.internal.o.g(linkedList, "<this>");
        Iterator it = linkedList.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            if (kotlin.jvm.internal.o.b(((y44.e) next).field_session_id, aVar.field_sessionId)) {
                break;
            }
            i16 = i17;
        }
        if (i16 >= 0 && i16 < linkedList.size()) {
            sVar.notifyItemChanged(i16);
        }
        return f0.f319900a;
    }
}
