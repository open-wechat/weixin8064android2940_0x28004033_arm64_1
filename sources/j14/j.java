package j14;

import com.tencent.mm.sdk.platformtools.m2;
import e65.u;
import rg0.j1;

/* loaded from: classes10.dex */
public class j implements a65.a {

    /* renamed from: a */
    public e65.b f276073a = null;

    @Override // a65.a
    public Object call(Object obj) {
        h65.b bVar = (h65.b) obj;
        if (!((Boolean) bVar.a(0)).booleanValue()) {
            m2.j("MicroMsg.SoterPrepareAskFunc", "not need prepare ask, return", null);
            return (Boolean) bVar.a(1);
        }
        this.f276073a = u.b();
        if (!jd5.b.c()) {
            return Boolean.FALSE;
        }
        pd5.e iVar = j1.a() ? new f14.i() : new f14.j();
        dd5.a.h();
        this.f276073a.b();
        jd5.b.d(new i(this, bVar), false, iVar);
        bVar.a(1);
        return (Boolean) bVar.a(1);
    }
}
