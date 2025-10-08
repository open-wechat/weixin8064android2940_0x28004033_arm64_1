package v44;

import ht4.u0;
import java.util.Iterator;
import java.util.LinkedList;
import oh5.f0;
import ph5.c0;

/* loaded from: classes9.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ u0 f378319d;

    /* renamed from: e */
    public final /* synthetic */ s f378320e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(u0 u0Var, s sVar) {
        super(0);
        this.f378319d = u0Var;
        this.f378320e = sVar;
    }

    @Override // di5.a
    public Object invoke() {
        u0 u0Var = this.f378319d;
        Object obj = u0Var.f264845d;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.conversation.data.TextStatusGreetingItem");
        y44.e eVar = (y44.e) obj;
        int i16 = u0Var.f264843b;
        int i17 = 0;
        s sVar = this.f378320e;
        if (i16 == 2) {
            sVar.f378330e.add(0, eVar);
            sVar.notifyItemInserted(0);
        } else if (i16 == 5) {
            LinkedList linkedList = sVar.f378330e;
            kotlin.jvm.internal.o.g(linkedList, "<this>");
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    i17 = -1;
                    break;
                }
                Object next = it.next();
                int i18 = i17 + 1;
                if (i17 < 0) {
                    c0.p();
                    throw null;
                }
                if (((y44.e) next).field_newMsgId == eVar.field_newMsgId) {
                    break;
                }
                i17 = i18;
            }
            if (i17 >= 0 && i17 < linkedList.size()) {
                linkedList.remove(i17);
                sVar.notifyItemRemoved(i17);
            }
        }
        return f0.f319900a;
    }
}
