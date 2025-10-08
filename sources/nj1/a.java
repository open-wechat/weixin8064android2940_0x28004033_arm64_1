package nj1;

import bv4.n0;
import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import dl.s2;
import java.io.IOException;
import kj1.y;

/* loaded from: classes.dex */
public class a extends n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws IOException {
        int i16;
        CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent = (CheckResUpdateCacheFileEvent) iEvent;
        if (checkResUpdateCacheFileEvent != null) {
            s2 s2Var = checkResUpdateCacheFileEvent.f51400g;
            int i17 = s2Var.f214046a;
            if (i17 == 62) {
                m2.j("BoxCheckResUpdateListener", "CheckResUpdateCacheFileEvent %d", Integer.valueOf(s2Var.f214047b));
                if (s2Var.f214047b == 2) {
                    String strGa = y.ga();
                    if (w6.k(strGa)) {
                        w6.h(strGa);
                    }
                    r6 r6Var = new r6(strGa);
                    if (!r6Var.r().m()) {
                        w6.v(r6Var.q());
                    }
                    w6.c(s2Var.f214048c, strGa);
                    ((y) n0.c(y.class)).Ca();
                }
            } else if (i17 == 73 && (i16 = s2Var.f214047b) == 1) {
                m2.j("BoxCheckResUpdateListener", "[checkResUpdateListener] word bank download, subtype: %d, file path: %s, version: %s, updated: %s", Integer.valueOf(i16), s2Var.f214048c, Integer.valueOf(s2Var.f214049d), Boolean.valueOf(s2Var.f214050e));
                y.Fa(s2Var.f214048c, false);
            }
        }
        return false;
    }
}
