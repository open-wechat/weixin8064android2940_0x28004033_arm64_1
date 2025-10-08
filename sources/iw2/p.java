package iw2;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import oh5.f0;
import rd5.t0;

/* loaded from: classes9.dex */
public final class p extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ dw2.z f274811d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(dw2.z zVar) {
        super(2);
        this.f274811d = zVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        List<i> result = (List) obj2;
        kotlin.jvm.internal.o.g(result, "result");
        dw2.z zVar = this.f274811d;
        if (zVar != null) {
            com.tencent.mm.plugin.game.ui.chat_tab.w wVar = (com.tencent.mm.plugin.game.ui.chat_tab.w) zVar;
            LinkedList linkedList = new LinkedList();
            if (!x8.L0(result)) {
                for (i iVar : result) {
                    com.tencent.mm.plugin.game.ui.chat_tab.a0 a0Var = new com.tencent.mm.plugin.game.ui.chat_tab.a0(wVar.f132883a, null);
                    a0Var.f132793d = iVar.field_updateTime / 1000;
                    a0Var.f132794e = iVar;
                    linkedList.add(a0Var);
                }
            }
            int size = linkedList.size();
            Collections.sort(linkedList);
            ((t0) t0.f344539d).B(new com.tencent.mm.plugin.game.ui.chat_tab.v(wVar, size, linkedList));
        }
        return f0.f319900a;
    }
}
