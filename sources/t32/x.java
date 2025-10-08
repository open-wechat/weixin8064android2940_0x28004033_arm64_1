package t32;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f360534d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ht4.u0 f360535e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(b0 b0Var, ht4.u0 u0Var) {
        super(0);
        this.f360534d = b0Var;
        this.f360535e = u0Var;
    }

    @Override // di5.a
    public Object invoke() {
        b0 b0Var = this.f360534d;
        String str = b0Var.f360389f;
        StringBuilder sb6 = new StringBuilder("[onConversationStorageChange] convScene = ");
        sb6.append(b0Var.f360397q);
        sb6.append(",eventData.eventId = ");
        ht4.u0 u0Var = this.f360535e;
        sb6.append(u0Var.f264843b);
        sb6.append(',');
        m2.j(str, sb6.toString(), null);
        int i16 = u0Var.f264843b;
        if (i16 == 1 || i16 == 2) {
            Object obj = u0Var.f264845d;
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.conv.FinderConversation");
            b0.y(b0Var, (t) obj);
        } else {
            ArrayList arrayList = b0Var.f360394n;
            HashMap map = b0Var.f360395o;
            if (i16 == 5) {
                Object obj2 = u0Var.f264845d;
                kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.conv.FinderConversation");
                t tVar = (t) obj2;
                int i17 = tVar.field_type;
                if (i17 == 1 && b0Var.f360396p == 1) {
                    t tVar2 = (t) map.get("findersayhisessionholder");
                    if (tVar2 != null) {
                        tVar2.field_unReadCount = 0;
                        tVar2.field_readStatus = 1;
                        int iIndexOf = arrayList.indexOf(tVar);
                        if (iIndexOf >= 0 && iIndexOf < arrayList.size()) {
                            b0Var.o(iIndexOf);
                        }
                    }
                } else if (i17 == 3 && b0Var.f360396p == 1) {
                    t tVar3 = (t) map.get("finderaliassessionholder");
                    if (tVar3 != null) {
                        tVar3.field_unReadCount = 0;
                        tVar3.field_readStatus = 1;
                        int iIndexOf2 = arrayList.indexOf(tVar);
                        if (iIndexOf2 >= 0 && iIndexOf2 < arrayList.size()) {
                            b0Var.o(iIndexOf2);
                        }
                    }
                } else {
                    int iA0 = ph5.n0.a0(arrayList, (t) map.get(tVar.field_sessionId));
                    tVar.D0();
                    if (iA0 >= 0 && iA0 < arrayList.size()) {
                        arrayList.set(iA0, tVar);
                        String field_sessionId = tVar.field_sessionId;
                        kotlin.jvm.internal.o.f(field_sessionId, "field_sessionId");
                        map.put(field_sessionId, tVar);
                        if (iA0 >= 0 && iA0 < arrayList.size()) {
                            b0Var.o(iA0);
                        }
                    }
                }
            } else if (i16 == 6) {
                Object obj3 = u0Var.f264845d;
                kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.conv.FinderConversation");
                t tVar4 = (t) obj3;
                int iA02 = ph5.n0.a0(arrayList, (t) map.get(tVar4.field_sessionId));
                if (iA02 >= 0 && iA02 < arrayList.size()) {
                    arrayList.remove(iA02);
                    map.remove(tVar4.field_sessionId);
                    b0Var.r(iA02);
                }
            } else if (i16 == 7) {
                Object obj4 = u0Var.f264845d;
                kotlin.jvm.internal.o.e(obj4, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.conv.FinderConversation");
                b0.y(b0Var, (t) obj4);
            }
        }
        return oh5.f0.f319900a;
    }
}
