package fu;

import bv4.n0;
import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.autogen.events.CheckResUpdatePreOperationEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.vfs.w6;
import dl.s2;
import dl.u2;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes6.dex */
public class d extends com.tencent.mm.sdk.event.n {
    public d() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        if (iEvent instanceof CheckResUpdatePreOperationEvent) {
            ((gj1.s) n0.c(gj1.s.class)).getClass();
            u2 u2Var = ((CheckResUpdatePreOperationEvent) iEvent).f51402g;
            if (29 == u2Var.f214200a && u2Var.f214202c == 0) {
                hy2.q.d(0);
            }
            return false;
        }
        if (iEvent instanceof CheckResUpdateCacheFileEvent) {
            ((gj1.s) n0.c(gj1.s.class)).getClass();
            s2 s2Var = ((CheckResUpdateCacheFileEvent) iEvent).f51400g;
            if (29 == s2Var.f214046a && s2Var.f214050e) {
                String strI = w6.i(s2Var.f214048c, false);
                hy2.q.c(0);
                ((hy2.r) hy2.r.f265669f.b()).b(strI);
            }
        }
        return false;
    }
}
