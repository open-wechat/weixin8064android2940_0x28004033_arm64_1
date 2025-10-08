package gl0;

import java.util.List;

/* loaded from: classes11.dex */
public final class y1 {
    public y1(kotlin.jvm.internal.i iVar) {
    }

    public final void a(String tag, String msg) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(msg, "msg");
        oh5.g gVar = z1.f254252d;
        synchronized (((List) gVar.getValue())) {
            y1 y1Var = z1.f254251c;
            ((List) gVar.getValue()).add(new z1(tag, msg));
        }
    }
}
