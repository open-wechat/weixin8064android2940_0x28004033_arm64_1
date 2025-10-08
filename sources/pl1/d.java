package pl1;

import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.storage.i8;
import dv0.k1;
import kotlin.jvm.internal.o;
import nt0.b2;
import nt0.g9;
import nt0.w1;
import r53.i3;
import r53.w3;
import rg0.j1;
import wq4.ap;
import wq4.bp;
import wq4.fp;

/* loaded from: classes7.dex */
public final class d extends a {

    /* renamed from: i */
    public final int f328130i;

    /* renamed from: m */
    public final String f328131m;

    /* renamed from: n */
    public final String f328132n;

    /* renamed from: o */
    public final String f328133o;

    /* renamed from: p */
    public final i8 f328134p;

    static {
        String str = z.f182616a;
    }

    public d(int i16, String session_id, String from_username, String to_username, String text, long j16) {
        long jMa;
        o.g(session_id, "session_id");
        o.g(from_username, "from_username");
        o.g(to_username, "to_username");
        o.g(text, "text");
        ap apVar = new ap();
        bp bpVar = new bp();
        bpVar.f395796d = text;
        apVar.f394975n = bpVar;
        apVar.f394974m = session_id;
        apVar.f394970f = to_username;
        apVar.f394969e = from_username;
        apVar.f394968d = 1;
        super(i16, apVar);
        this.f328130i = i16;
        this.f328131m = session_id;
        this.f328132n = from_username;
        this.f328133o = to_username;
        i8 i8Var = new i8();
        this.f328134p = i8Var;
        i8Var.C1(1);
        i8Var.G1(session_id);
        i8Var.h1(g9.o(session_id));
        i8Var.p1(1);
        i8Var.g1(text);
        i8Var.setType(b2.A(to_username));
        i8Var.r3(((k1) ((w3) n0.c(w3.class))).aa(i8Var));
        if (j16 > 0) {
            ((u1) ((i3) j1.s(i3.class))).Ka().vb(j16, i8Var, true);
            i8Var.setMsgId(j16);
            jMa = j16;
        } else {
            jMa = ((u1) ((i3) j1.s(i3.class))).Ka().Ma(i8Var, false);
        }
        i8Var.setMsgId(jMa);
        this.f328116d.f394971g = z2.a(w1.s()) + session_id + jMa + '_' + (i8Var.getCreateTime() / 1000);
        this.f328116d.f394972h = i8Var.G;
        m2.j("Byp.CgiBypSendText", "[CgiBypSendText] bizType=" + i16 + " msgId=" + j16 + " clientId=" + jMa + " sessionId=" + session_id + " toUsername=" + to_username + " fromUsername=" + from_username + " text=", null);
    }

    @Override // pl1.a
    public long K() {
        return this.f328134p.getMsgId();
    }

    @Override // pl1.a
    public void L(int i16, int i17, String str, fp resp) {
        o.g(resp, "resp");
        m2.e("Byp.CgiBypSendText", "[onSendFailed] bizType=" + this.f328130i + " sessionId=" + this.f328131m + " toUsername=" + this.f328133o + " fromUsername=" + this.f328132n + " text=,errCode" + i17, null);
        i8 i8Var = this.f328134p;
        i8Var.C1(5);
        ((u1) ((i3) j1.s(i3.class))).Ka().sb(i8Var.getMsgId(), i8Var);
    }

    @Override // pl1.a
    public void M(fp resp) {
        o.g(resp, "resp");
        i8 i8Var = this.f328134p;
        i8Var.C1(2);
        i8Var.v1(resp.f399271d);
        ((u1) ((i3) j1.s(i3.class))).Ka().sb(i8Var.getMsgId(), i8Var);
        m2.j("Byp.CgiBypSendText", "[onSendSuccessfully] bizType=" + this.f328130i + " msgSvrId=" + resp.f399271d + " text= sessionId=" + this.f328131m + " toUsername=" + this.f328133o + " fromUsername=" + this.f328132n, null);
    }
}
