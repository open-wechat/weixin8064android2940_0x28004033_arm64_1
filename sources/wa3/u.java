package wa3;

import bv4.n0;
import com.tencent.mm.autogen.events.LocalCheckResUpdateCacheFileEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.ej;

/* loaded from: classes6.dex */
public final class u extends com.tencent.mm.sdk.event.n {
    public u() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        LocalCheckResUpdateCacheFileEvent event = (LocalCheckResUpdateCacheFileEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        ej ejVar = event.f51827g;
        int i16 = ejVar.f212721a;
        if (i16 == 87) {
            if (ejVar.f212722b != 1) {
                return false;
            }
            sa3.s sVar = (sa3.s) n0.c(sa3.s.class);
            String filePath = ejVar.f212723c;
            kotlin.jvm.internal.o.f(filePath, "filePath");
            sVar.da(filePath);
            return false;
        }
        if (i16 != 92) {
            return false;
        }
        int i17 = ejVar.f212722b;
        if (i17 == 1) {
            sa3.s sVar2 = (sa3.s) n0.c(sa3.s.class);
            String filePath2 = ejVar.f212723c;
            kotlin.jvm.internal.o.f(filePath2, "filePath");
            sVar2.fa(filePath2);
            return false;
        }
        if (i17 != 2) {
            return false;
        }
        sa3.s sVar3 = (sa3.s) n0.c(sa3.s.class);
        String filePath3 = ejVar.f212723c;
        kotlin.jvm.internal.o.f(filePath3, "filePath");
        sVar3.aa(filePath3);
        return false;
    }
}
