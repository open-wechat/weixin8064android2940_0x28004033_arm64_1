package wm4;

import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.sdk.event.IEvent;
import java.util.LinkedHashSet;

/* loaded from: classes6.dex */
public final class m1 extends com.tencent.mm.sdk.event.n {
    public m1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        CheckResUpdateCacheFileEvent event = (CheckResUpdateCacheFileEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        dl.s2 s2Var = event.f51400g;
        int i16 = s2Var.f214046a;
        boolean z16 = s2Var.f214050e;
        p3 p3Var = p3.f393888a;
        if (!p3.f393892e.contains(Integer.valueOf(i16))) {
            return false;
        }
        dl.s2 s2Var2 = event.f51400g;
        int i17 = s2Var2.f214047b;
        String str = s2Var2.f214048c;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeVisModelMgr", "getRes: " + i16 + ", " + i17 + ", " + str + ", " + z16, null);
        if (!z16 || str == null) {
            return false;
        }
        p3Var.a(i16, i17, str);
        p3Var.f();
        LinkedHashSet linkedHashSet = p3.f393893f;
        synchronized (linkedHashSet) {
            if (!linkedHashSet.isEmpty()) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(i16);
                sb6.append('.');
                sb6.append(i17);
                linkedHashSet.remove(sb6.toString());
                if (linkedHashSet.isEmpty()) {
                    l4.f393854a.c();
                }
            }
        }
        return false;
    }
}
