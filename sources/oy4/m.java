package oy4;

import com.tencent.mm.autogen.events.RepairerActionEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.storage.s1;
import dl.vq;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class m extends com.tencent.mm.sdk.event.n {
    public m() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        Class cls;
        RepairerActionEvent event = (RepairerActionEvent) iEvent;
        o.g(event, "event");
        vq vqVar = event.f52026g;
        int i16 = 0;
        if (vqVar.f214394a != 1) {
            return false;
        }
        Class[] clsArr = l.f323157c;
        while (true) {
            if (i16 >= 6) {
                cls = null;
                break;
            }
            cls = clsArr[i16];
            if (o.b(((ur4.h) cls.newInstance()).k(), vqVar.f214395b)) {
                break;
            }
            i16++;
        }
        if (cls == null) {
            return true;
        }
        l.f323159e.put(((ur4.h) cls.newInstance()).j(), Integer.valueOf(s1.a(vqVar.f214396c)));
        return true;
    }
}
