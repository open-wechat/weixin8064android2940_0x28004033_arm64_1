package wm4;

import com.tencent.mm.autogen.events.CheckResUpdatePreOperationEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.vfs.w6;
import java.util.LinkedHashSet;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public final class k1 extends com.tencent.mm.sdk.event.n {
    public k1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        CheckResUpdatePreOperationEvent event = (CheckResUpdatePreOperationEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        dl.u2 u2Var = event.f51402g;
        int i16 = u2Var.f214200a;
        int i17 = u2Var.f214201b;
        if (!p3.f393892e.contains(Integer.valueOf(i16))) {
            return false;
        }
        int i18 = event.f51402g.f214202c;
        if (i18 != 2) {
            if (i18 != 0) {
                return false;
            }
            LinkedHashSet linkedHashSet = p3.f393893f;
            synchronized (linkedHashSet) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(i16);
                sb6.append('.');
                sb6.append(i17);
                linkedHashSet.add(sb6.toString());
            }
            return false;
        }
        String str = a3.f393686e + '/' + i16 + '.' + i17;
        if (!w6.k(str)) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WeVisModelMgr", "operation: delete res " + i16 + '.' + i17, null);
        w6.f(str);
        LinkedList NewConfigList = p3.f393890c.f395944d;
        kotlin.jvm.internal.o.f(NewConfigList, "NewConfigList");
        ah0.v.c0(NewConfigList, new i1(i16, i17));
        ah0.v.c0(p3.f393889b, new j1(i16, i17));
        l4.f393854a.b(2, i16, i17);
        return false;
    }
}
