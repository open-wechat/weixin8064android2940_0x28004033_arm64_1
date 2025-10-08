package androidx.compose.foundation.lazy.layout;

import j1.p4;
import j1.r4;
import j1.u2;

/* loaded from: classes12.dex */
public final class v {

    /* renamed from: a */
    public final u2 f6106a = r4.c(null, null, 2, null);

    public final t a(int i16, long j16) {
        u uVar = (u) ((p4) this.f6106a).getValue();
        if (uVar == null) {
            return b.f6067a;
        }
        x xVar = (x) uVar;
        w wVar = new w(i16, j16, null);
        xVar.f6116h.b(wVar);
        if (xVar.f6119n) {
            return wVar;
        }
        xVar.f6119n = true;
        xVar.f6115g.post(xVar);
        return wVar;
    }
}
