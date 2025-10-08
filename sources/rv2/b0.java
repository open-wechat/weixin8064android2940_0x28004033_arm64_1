package rv2;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes9.dex */
public class b0 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f349763a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0 f349764b;

    public b0(c0 c0Var, long j16) {
        this.f349764b = c0Var;
        this.f349763a = j16;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameHaowanPublishImpl", "errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        c0 c0Var = this.f349764b;
        c0Var.f349769d.put("costtime", Long.valueOf(System.currentTimeMillis() - this.f349763a));
        Integer numValueOf = Integer.valueOf(((yt2.x) oVar.f66621b.f66604a).f439504g);
        Map map = c0Var.f349769d;
        map.put("topicid", numValueOf);
        int i18 = c0Var.f349774i;
        vt2.m1 m1Var = c0Var.f349772g;
        d0 d0Var = c0Var.f349775m;
        String str2 = c0Var.f349771f;
        if (i16 != 0 || i17 != 0) {
            ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).da().e1(str2, 1);
            if (m1Var.f386096a) {
                vt2.i1 i1Var = pv2.f.f331121a;
                if (i1Var != null) {
                    i1Var.a("publish error");
                    pv2.f.f331121a = null;
                }
                d0.aa(d0Var, false, m1Var.f386097b);
            }
            d0Var.fa(str2, i17 > 0 ? -i17 : i17);
            map.put("failid", Integer.valueOf(i17));
            com.tencent.mm.game.report.l.c(com.tencent.mm.sdk.platformtools.a3.f181960a, 87, 8765, 0, 56, c0Var.f349773h, vd0.a.a(i18, map));
            return;
        }
        g0 g0VarDa = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).da();
        g0VarDa.getClass();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str2);
        g0VarDa.x0(linkedList);
        if (m1Var.f386096a) {
            String str3 = m1Var.f386097b;
            if (m1Var.f386098c && !x8.K0(str3)) {
                d0.aa(d0Var, true, str3);
                ((com.tencent.mm.plugin.game.p0) ((vt2.l1) bv4.n0.c(vt2.l1.class))).getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(str3);
                ((yu2.d) ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).fa()).G0(arrayList);
            }
            vt2.i1 i1Var2 = pv2.f.f331121a;
            if (i1Var2 != null) {
                i1Var2.onSuccess();
                pv2.f.f331121a = null;
            }
        }
        d0Var.fa(str2, 0);
        com.tencent.mm.game.report.l.c(com.tencent.mm.sdk.platformtools.a3.f181960a, 87, 8765, 0, 48, c0Var.f349773h, vd0.a.a(i18, map));
    }
}
