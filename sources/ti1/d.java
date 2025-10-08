package ti1;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.LbsSayHiEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.o3;
import com.tencent.mm.storage.w7;
import nt0.g9;
import nt0.n8;
import nt0.o9;
import nt0.w6;
import nt0.x7;
import r53.u2;
import wq4.b4;

/* loaded from: classes7.dex */
public class d implements u2 {
    public final void a(b4 b4Var, o9 o9Var, d3 d3Var) {
        String strG = yy0.j1.g(b4Var.f395284e);
        n8.b().q().w(73729, 1);
        String strS0 = d3Var.S0();
        w7 w7Var = new w7();
        w7Var.field_content = yy0.j1.g(b4Var.f395287h);
        w7Var.field_createtime = x8.i1();
        w7Var.field_imgpath = "";
        w7Var.field_sayhicontent = b4Var.f395286g == 3 ? a3.f181960a.getString(R.string.h7b) : yy0.j1.g(b4Var.f395287h);
        w7Var.field_sayhiuser = strG;
        w7Var.field_scene = 18;
        int i16 = b4Var.f395288i;
        w7Var.field_status = i16 > 3 ? i16 : 3;
        w7Var.field_svrid = b4Var.f395294r;
        w7Var.field_talker = strS0;
        w7Var.field_type = b4Var.f395286g;
        w7Var.field_isSend = 0;
        w7Var.field_sayhiencryptuser = strG;
        w7Var.field_ticket = o9Var.f314372i;
        yv0.w.fa().insert(w7Var);
        LbsSayHiEvent lbsSayHiEvent = new LbsSayHiEvent();
        lbsSayHiEvent.f51811g.f213767a = strG;
        lbsSayHiEvent.e();
    }

    @Override // r53.u2
    public void l(com.tencent.mm.modelbase.p0 p0Var, i8 i8Var, String str, String str2, boolean z16) {
        b4 b4Var = p0Var.f66635a;
        o9 o9VarW = g9.w(b4Var.f395292p);
        if (o9VarW != null) {
            i8Var.n3(o9VarW.f314369f);
            i8Var.m3(o9VarW.f314370g);
            i8Var.f1(o9VarW.f314368e);
            m2.j("MicroMsg.BaseMsgCallbackImpl", "bizClientMsgId = %s", o9VarW.f314368e);
            if (o9VarW.f314372i == null || o9VarW.f314373j != 1 || b4Var.f395286g == 10000) {
                return;
            }
            d3 d3VarN = ((o3) n8.b().r()).n(str, true);
            if (d3VarN != null && ((int) d3VarN.f61774x2) > 0) {
                a(b4Var, o9VarW, d3VarN);
                return;
            }
            ((w6) x7.a()).a(str, null, new c(this, str, b4Var, o9VarW));
        }
    }

    @Override // r53.u2
    public void m(com.tencent.mm.modelbase.p0 p0Var, i8 i8Var, String str, String str2, boolean z16) {
    }
}
