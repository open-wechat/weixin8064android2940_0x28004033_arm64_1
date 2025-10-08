package sx1;

import com.tencent.mm.autogen.events.FinderBizEvent;
import ux1.o;

/* loaded from: classes14.dex */
public abstract class e {
    public static final void a(String str, Integer num, int i16) {
        if (str == null || num == null) {
            return;
        }
        num.intValue();
        ux1.i iVar = o.f376758a;
        if ((kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.ui.FinderHomeUI", str) || kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.ui.FinderHomeAffinityUI", str) || kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.ui.FinderConversationUI", str) || kotlin.jvm.internal.o.b("FinderHomeUI", str) || kotlin.jvm.internal.o.b("FinderHomeAffinityUI", str) || kotlin.jvm.internal.o.b("FinderConversationUI", str)) || ((i16 == 2 || i16 == 3) && kotlin.jvm.internal.o.b(com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.f94238a.c(), "143"))) {
            FinderBizEvent finderBizEvent = new FinderBizEvent();
            finderBizEvent.f51606g.getClass();
            num.intValue();
            finderBizEvent.e();
        }
    }
}
