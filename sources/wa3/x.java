package wa3;

import bv4.n0;
import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.s2;

/* loaded from: classes.dex */
public final class x extends com.tencent.mm.sdk.event.n {
    public x() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        CheckResUpdateCacheFileEvent event = (CheckResUpdateCacheFileEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        s2 s2Var = event.f51400g;
        int i16 = s2Var.f214046a;
        if (i16 == 87) {
            if (s2Var.f214047b != 1) {
                return false;
            }
            sa3.s sVar = (sa3.s) n0.c(sa3.s.class);
            String filePath = s2Var.f214048c;
            kotlin.jvm.internal.o.f(filePath, "filePath");
            sVar.da(filePath);
            return false;
        }
        if (i16 != 92) {
            return false;
        }
        int i17 = s2Var.f214047b;
        if (i17 == 1) {
            sa3.s sVar2 = (sa3.s) n0.c(sa3.s.class);
            String filePath2 = s2Var.f214048c;
            kotlin.jvm.internal.o.f(filePath2, "filePath");
            sVar2.fa(filePath2);
            return false;
        }
        if (i17 != 2) {
            return false;
        }
        sa3.s sVar3 = (sa3.s) n0.c(sa3.s.class);
        String filePath3 = s2Var.f214048c;
        kotlin.jvm.internal.o.f(filePath3, "filePath");
        sVar3.aa(filePath3);
        return false;
    }
}
