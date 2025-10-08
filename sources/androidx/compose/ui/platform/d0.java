package androidx.compose.ui.platform;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes12.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public final u2.k f6217a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f6218b;

    public d0(u2.x semanticsNode, Map currentSemanticsNodes) {
        kotlin.jvm.internal.o.g(semanticsNode, "semanticsNode");
        kotlin.jvm.internal.o.g(currentSemanticsNodes, "currentSemanticsNodes");
        this.f6217a = semanticsNode.f369101e;
        this.f6218b = new LinkedHashSet();
        List listH = semanticsNode.h();
        int size = listH.size();
        for (int i16 = 0; i16 < size; i16++) {
            u2.x xVar = (u2.x) listH.get(i16);
            if (currentSemanticsNodes.containsKey(Integer.valueOf(xVar.f369102f))) {
                this.f6218b.add(Integer.valueOf(xVar.f369102f));
            }
        }
    }
}
