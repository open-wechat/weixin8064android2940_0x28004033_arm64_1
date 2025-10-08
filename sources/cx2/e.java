package cx2;

import android.util.Pair;
import bv4.n0;
import bv4.w;
import com.tencent.mm.pluginsdk.model.app.t0;
import com.tencent.mm.sdk.platformtools.m2;
import gx2.j;
import gx2.p;
import nt0.w1;
import rg0.j1;
import rn0.d1;
import rn0.q;
import ww.w0;

@cv4.b
/* loaded from: classes7.dex */
public class e extends w {

    /* renamed from: d */
    public j f206681d = null;

    /* renamed from: e */
    public hx2.c f206682e = null;

    /* renamed from: f */
    public p f206683f = null;

    public j aa() {
        j1.b().c();
        if (this.f206681d == null) {
            this.f206681d = new j();
        }
        return this.f206681d;
    }

    public p da() {
        j1.b().c();
        if (this.f206683f == null) {
            this.f206683f = new p();
        }
        return this.f206683f;
    }

    public hx2.c fa() {
        j1.b().c();
        if (this.f206682e == null) {
            j1.i();
            this.f206682e = new hx2.c(j1.u().f345459f);
        }
        return this.f206682e;
    }

    public void ga(String str, String str2, hx2.a aVar, hx2.a aVar2, hx2.a aVar3, boolean z16) {
        if (aVar2 == null) {
            return;
        }
        q qVar = new q();
        qVar.f347423f = str;
        qVar.f347435i = 53;
        qVar.f347478s2 = new Pair(aVar2.field_key, gx2.g.a(str, aVar2, false));
        ((w0) d1.a()).getClass();
        Pair pairI = t0.I(qVar, "", "", str2, "", null);
        if (z16) {
            ((e) n0.c(e.class)).da().a(((Long) pairI.second).longValue(), aVar2, aVar3, true, 1);
        } else if (!z16) {
            ((e) n0.c(e.class)).da().i(aVar2, aVar3, 1);
        }
        gx2.g.L(((Long) pairI.second).longValue(), w1.s(), aVar, str2);
        m2.j("MicroMsg.groupsolitaire.PluginGroupSolitaire", "sendGroupSolitatire() content ret:%s", pairI);
    }
}
