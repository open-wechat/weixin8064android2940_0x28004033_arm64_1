package b45;

import android.content.Context;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import java.util.LinkedList;
import java.util.List;
import nt0.ub;
import wq4.u26;

/* loaded from: classes7.dex */
public class f2 implements hb0.s0 {

    /* renamed from: d, reason: collision with root package name */
    public final List f12079d;

    /* renamed from: e, reason: collision with root package name */
    public final String f12080e;

    /* renamed from: f, reason: collision with root package name */
    public final int f12081f;

    /* renamed from: g, reason: collision with root package name */
    public final int f12082g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f12083h;

    /* renamed from: i, reason: collision with root package name */
    public final long f12084i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f12085m;

    /* renamed from: n, reason: collision with root package name */
    public final String f12086n;

    public f2(List list, String str, int i16, int i17, int i18, boolean z16, long j16, boolean z17, String str2) {
        this.f12079d = list;
        this.f12080e = str;
        this.f12081f = i16;
        this.f12082g = i17;
        this.f12083h = z16;
        this.f12084i = j16;
        this.f12085m = z17;
        this.f12086n = str2;
    }

    @Override // hb0.s0
    public void l(hb0.p0 p0Var) {
        u26 u26Var;
        String str = p0Var.f260401a;
        ((gb0.i1) ((hb0.v0) bv4.n0.c(hb0.v0.class))).getClass();
        aw0.t2 t2VarG = aw0.b3.g(str);
        if (t2VarG != null && t2VarG.f9972i == 199 && str.equals(this.f12080e)) {
            g2 g2Var = new g2(null);
            LinkedList linkedList = new LinkedList();
            g2Var.f12100a = linkedList;
            List<String> list = this.f12079d;
            linkedList.addAll(list);
            for (String str2 : list) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgRetransmitUI", "copy video after download %s", str2);
                int i16 = MsgRetransmitUI.B1;
                com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.MsgRetransmitUI", "start copy video", new Object[0]);
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                e2 e2Var = new e2();
                e2Var.f12041b = context;
                e2Var.f12045f = str;
                e2Var.f12043d = this.f12081f;
                e2Var.f12044e = this.f12082g;
                e2Var.f12049j = false;
                e2Var.f12047h = str2;
                e2Var.f12050k = true;
                e2Var.f12051l = this.f12083h;
                e2Var.f12054o = g2Var;
                aw0.t2 t2VarG2 = aw0.b3.g(str);
                if (t2VarG2 != null && (u26Var = t2VarG2.E) != null) {
                    e2Var.f12053n = u26Var;
                    e2Var.f12055p = t2VarG2.h();
                    e2Var.f12056q = new g73.a(t2VarG2.f9977n, t2VarG2.f9981r);
                }
                if (t2VarG2 != null) {
                    e2Var.f12058s = t2VarG2.N;
                }
                e2Var.execute(new Object[0]);
                ub.d().a(ub.f314498d, null);
                long j16 = this.f12084i;
                if (j16 != -1) {
                    i8 i8VarCh = sn0.g0.ch(this.f12086n, j16);
                    boolean zE4 = com.tencent.mm.storage.d3.E4(str2);
                    com.tencent.mm.ui.chatting.e.c(zE4 ? com.tencent.mm.ui.chatting.c.Chatroom : com.tencent.mm.ui.chatting.c.Chat, this.f12085m ? com.tencent.mm.ui.chatting.d.Full : com.tencent.mm.ui.chatting.d.Samll, i8VarCh, zE4 ? ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(str2) : 0);
                }
            }
        }
    }
}
