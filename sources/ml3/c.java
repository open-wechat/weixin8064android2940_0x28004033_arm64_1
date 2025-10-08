package ml3;

import java.util.ArrayList;
import oh5.f0;

/* loaded from: classes.dex */
public final /* synthetic */ class c extends kotlin.jvm.internal.m implements di5.l {
    public c(Object obj) {
        super(1, obj, f.class, "processState", "processState(Lcom/tencent/mm/plugin/repairer/ui/monitor/RepairerMonitorState;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        r p06 = (r) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        ((f) this.receiver).getClass();
        ft4.d dVar = p06.f233567d;
        if (dVar != null && (dVar instanceof g)) {
            ((ArrayList) p06.f305808f).addAll(((g) dVar).f305795b);
        }
        return f0.f319900a;
    }
}
