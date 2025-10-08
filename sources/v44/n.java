package v44;

import ht4.u0;
import java.util.Iterator;
import java.util.LinkedList;
import oh5.f0;
import ph5.c0;

/* loaded from: classes9.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ u0 f378321d;

    /* renamed from: e */
    public final /* synthetic */ s f378322e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(u0 u0Var, s sVar) {
        super(0);
        this.f378321d = u0Var;
        this.f378322e = sVar;
    }

    @Override // di5.a
    public Object invoke() {
        u0 u0Var = this.f378321d;
        Object obj = u0Var.f264845d;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.model.storage.TextStatusStrangerContact");
        b64.r rVar = (b64.r) obj;
        int i16 = u0Var.f264843b;
        if (i16 == 2 || i16 == 3) {
            s sVar = this.f378322e;
            LinkedList linkedList = sVar.f378330e;
            kotlin.jvm.internal.o.g(linkedList, "<this>");
            LinkedList linkedList2 = new LinkedList();
            int i17 = 0;
            for (Object obj2 : linkedList) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    c0.p();
                    throw null;
                }
                if (kotlin.jvm.internal.o.b(((y44.e) obj2).field_session_id, rVar.field_sessionId)) {
                    linkedList2.add(Integer.valueOf(i17));
                }
                i17 = i18;
            }
            Iterator it = linkedList2.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (iIntValue >= 0 && iIntValue < linkedList.size()) {
                    sVar.notifyItemChanged(iIntValue);
                }
            }
        }
        return f0.f319900a;
    }
}
