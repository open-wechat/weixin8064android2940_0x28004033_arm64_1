package dq;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class x0 implements c65.b {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f215408d = new LinkedList();

    public final void a() {
        m2.j("MicroMsg.PanelLifeCycle", "clear: ", null);
        LinkedList linkedList = this.f215408d;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((c65.a) it.next()).dead();
        }
        linkedList.clear();
    }

    @Override // c65.b
    public void keep(c65.a iLifeCycle) {
        kotlin.jvm.internal.o.g(iLifeCycle, "iLifeCycle");
        m2.j("MicroMsg.PanelLifeCycle", "keep: " + iLifeCycle, null);
        LinkedList linkedList = this.f215408d;
        if (linkedList.contains(iLifeCycle)) {
            return;
        }
        linkedList.add(iLifeCycle);
    }
}
