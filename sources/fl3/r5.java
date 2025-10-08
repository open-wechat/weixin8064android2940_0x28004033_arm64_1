package fl3;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final /* synthetic */ class r5 extends kotlin.jvm.internal.m implements di5.l {
    public r5(Object obj) {
        super(1, obj, v5.class, "processState", "processState(Lcom/tencent/mm/plugin/repairer/ui/demo/RepairerSvgDemoState;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        g6 p06 = (g6) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        ((v5) this.receiver).getClass();
        ft4.d dVar = p06.f233567d;
        if (dVar != null && (dVar instanceof w5)) {
            ((ArrayList) p06.f231373f).addAll(((w5) dVar).f231510b);
        }
        return oh5.f0.f319900a;
    }
}
