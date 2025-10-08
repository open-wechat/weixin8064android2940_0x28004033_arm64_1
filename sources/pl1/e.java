package pl1;

import aw0.b3;
import aw0.o1;
import aw0.t2;
import bv4.n0;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.sdk.platformtools.z2;
import dm.g;
import gb0.i1;
import hb0.i0;
import hb0.v0;
import kotlin.jvm.internal.o;
import nt0.kc;
import nt0.w1;
import wq4.ap;
import wq4.cp;
import wq4.fp;
import wq4.wh6;
import wq4.xh6;

/* loaded from: classes7.dex */
public final class e extends a {

    /* renamed from: i */
    public final i0 f328135i;

    static {
        String str = z.f182616a;
    }

    public e(int i16, String session_id, String from_username, String to_username, i0 fakeScene) {
        o.g(session_id, "session_id");
        o.g(from_username, "from_username");
        o.g(to_username, "to_username");
        o.g(fakeScene, "fakeScene");
        ap apVar = new ap();
        apVar.f394977p = new cp();
        apVar.f394974m = session_id;
        apVar.f394969e = from_username;
        apVar.f394970f = to_username;
        apVar.f394968d = 43;
        apVar.f394971g = z2.a(w1.s()) + session_id + ((o1) fakeScene).f9852f + '_' + (kc.c() / 1000);
        super(i16, apVar);
        this.f328135i = fakeScene;
    }

    @Override // pl1.a, com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) throws Throwable {
        v0 v0Var = (v0) n0.c(v0.class);
        i0 i0Var = this.f328135i;
        String str = ((o1) i0Var).f9852f;
        ((i1) v0Var).getClass();
        t2 t2VarG = b3.g(str);
        if (t2VarG == null) {
            m2.e("Byp.CgiBypSendVideo", "null == info %s", ((o1) i0Var).f9852f);
            ((o1) i0Var).f9859p.a(3, -1);
            return -1;
        }
        wh6 wh6VarK = ((o1) i0Var).K(t2VarG, u0Var);
        String str2 = wh6VarK.f413412t;
        ap apVar = this.f328116d;
        apVar.f394972h = str2;
        cp cpVar = apVar.f394977p;
        cpVar.f396619d = wh6VarK.f413416v;
        cpVar.f396620e = wh6VarK.f413414u;
        cpVar.f396621f = 43;
        cpVar.f396622g = wh6VarK.f413400m;
        cpVar.f396623h = wh6VarK.f413403p;
        cpVar.f396624i = wh6VarK.B;
        cpVar.f396625m = wh6VarK.f413419x;
        cpVar.f396626n = wh6VarK.f413421y;
        cpVar.f396627o = wh6VarK.A;
        cpVar.f396628p = wh6VarK.f413423z;
        cpVar.f396629q = wh6VarK.E;
        cpVar.f396631s = wh6VarK.Q;
        g gVar = ((o1) i0Var).f9857n;
        cpVar.f396630r = String.valueOf(gVar != null ? Integer.valueOf(gVar.field_videoFormat) : null);
        m2.j("Byp.CgiBypSendVideo", "[doScene] " + cpVar.f396627o + ':' + cpVar.f396628p + ", " + ((o1) i0Var).f9852f, null);
        return dispatch(sVar, this.f328117e, this);
    }

    @Override // pl1.a, com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 rr5, byte[] bArr) throws Throwable {
        o.g(rr5, "rr");
        xh6 xh6Var = new xh6();
        com.tencent.mm.protobuf.f fVar = ((com.tencent.mm.modelbase.o) rr5).f66621b.f66604a;
        o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.BypSendResponse");
        fp fpVar = (fp) fVar;
        xh6Var.f414332h = fpVar.f399271d;
        m2.j("Byp.CgiBypSendVideo", "[onCgiBack] errType=" + i17 + " errCode=" + i18 + " errMsg=" + str + " newmsgid=" + fpVar.f399271d, null);
        ((o1) this.f328135i).M(i16, i17, i18, str, xh6Var, this);
    }
}
