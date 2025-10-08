package tk0;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import s65.a1;

@cv4.b
/* loaded from: classes8.dex */
public final class a0 extends bv4.w implements r {

    /* renamed from: d */
    public final HashMap f365088d = new HashMap();

    /* renamed from: e */
    public final List f365089e = ph5.b0.c("MagicAdMiniProgram");

    public void aa(t jumpTo) {
        kotlin.jvm.internal.o.g(jumpTo, "jumpTo");
        a1.f(new x(this, jumpTo));
    }

    public void da(String bizScene, String bizSubScene, String cardId, a action, boolean z16, String traceId, Map extMap) {
        kotlin.jvm.internal.o.g(bizScene, "bizScene");
        kotlin.jvm.internal.o.g(bizSubScene, "bizSubScene");
        kotlin.jvm.internal.o.g(cardId, "cardId");
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(traceId, "traceId");
        kotlin.jvm.internal.o.g(extMap, "extMap");
        if (this.f365089e.contains(bizScene)) {
            a1.f(new z(action, this, cardId, bizScene, bizSubScene, z16, traceId, extMap));
        }
    }
}
