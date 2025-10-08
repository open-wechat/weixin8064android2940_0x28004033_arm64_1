package c90;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ String f20929d;

    /* renamed from: e */
    public final /* synthetic */ LinkedList f20930e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str, LinkedList linkedList) {
        super(0);
        this.f20929d = str;
        this.f20930e = linkedList;
    }

    @Override // di5.a
    public Object invoke() {
        l73.c cVar = l73.c.f296390a;
        String msgTalker = this.f20929d;
        kotlin.jvm.internal.o.g(msgTalker, "msgTalker");
        LinkedList recentAtRecord = this.f20930e;
        kotlin.jvm.internal.o.g(recentAtRecord, "recentAtRecord");
        ln4.a aVarA = cVar.a(msgTalker);
        if (aVarA == null) {
            aVarA = new ln4.a();
        }
        aVarA.t(recentAtRecord);
        cVar.b().a(msgTalker, aVarA.toXml(), false);
        return oh5.f0.f319900a;
    }
}
