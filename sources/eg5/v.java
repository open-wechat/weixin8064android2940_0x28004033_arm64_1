package eg5;

import gg5.t0;
import gg5.v0;
import gg5.w3;
import gg5.x3;

/* loaded from: classes6.dex */
public class v extends v0 {

    /* renamed from: f */
    public final /* synthetic */ w f221285f;

    public v(w wVar) {
        this.f221285f = wVar;
    }

    @Override // gg5.v0
    public Object d(Object[] objArr) {
        w wVar = this.f221285f;
        x xVar = wVar.f221287b;
        dg5.i iVar = new dg5.i();
        f fVar = wVar.f221286a;
        iVar.b(fVar);
        iVar.f211237e = 2;
        iVar.f211240h = System.currentTimeMillis();
        int iIntValue = x.c(fVar).intValue();
        iVar.a(iIntValue);
        return Integer.valueOf(iIntValue);
    }

    @Override // gg5.v0
    public void g(Object obj) {
        Integer num = (Integer) obj;
        int iIntValue = num.intValue();
        w wVar = this.f221285f;
        if (iIntValue != 0) {
            wVar.f(num.intValue(), wVar.f221286a.f221237a);
            return;
        }
        gg5.m0 m0Var = wVar.f221286a.f221237a;
        w3.f("XWebRuntimeDownloadListener", "onXWebUpdateCompleted");
        if (m0Var != null) {
            m0Var.Q(null);
        }
        i0.a();
        h0.b();
        if (x3.a("XWEB_USER_INFO", false).getInt("USER_ID", 0) != 0) {
            return;
        }
        t0.e(1749L, 21L, 1L);
    }
}
