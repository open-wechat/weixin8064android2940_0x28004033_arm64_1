package com.tencent.mm.plugin.subapp.jdbiz;

import android.content.Context;
import android.os.Looper;
import bv4.n0;
import bv4.w;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.HashMap;
import java.util.Map;
import nt0.n8;
import rg0.j1;

@cv4.b
/* loaded from: classes9.dex */
public class q extends w implements qp4.q {

    /* renamed from: d */
    public o f162256d = null;

    /* renamed from: e */
    public final Map f162257e = new HashMap();

    public q() {
        StringBuilder sb6 = new StringBuilder("new SubCoreJDBiz this: ");
        sb6.append(hashCode());
        sb6.append(" stack: ");
        boolean z16 = x8.f182599a;
        sb6.append(new c4());
        m2.j("MicroMsg.SubCoreJdIP6", sb6.toString(), null);
    }

    public static void Ka(o oVar) {
        j1.b().c();
        q qVarGa = ga();
        if (qVarGa.f162256d == null) {
            qVarGa.f162256d = o.a();
        }
        String str = qVarGa.f162256d.f162255s;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        String str2 = oVar.f162255s;
        if (str2 == null) {
            str2 = "";
        }
        m2.j("MicroMsg.SubCoreJdIP6", "updatejdMsgContent old: %s new: %s", str, str2);
        if (!oVar.c(qVarGa.f162256d)) {
            m2.j("MicroMsg.SubCoreJdIP6", "fo zu baoyou! the activityid is same", null);
            return;
        }
        if (!x8.K0(oVar.f162243g) || oVar.f162242f) {
            n8.b().q().w(327939, "1");
        }
        if (oVar.f162241e) {
            n8.b().q().w(327938, "1");
        } else {
            n8.b().q().w(327938, "");
        }
        qVarGa.f162256d = oVar;
        n8.b().q().w(327942, oVar.f162255s);
        new q3(Looper.getMainLooper()).post(new p(qVarGa));
        j1.u().d().x(y2.USERINFO_JD_ENTRANCE_RESET_EXPOSURE_FLAG_BOOLEAN_SYNC, Boolean.TRUE);
    }

    public static String fa(String str, int i16) {
        if (-1 != str.indexOf(35)) {
            return str;
        }
        if (-1 == str.indexOf(63)) {
            return str + "?wc_scene=" + i16;
        }
        return str + "&wc_scene=" + i16;
    }

    public static q ga() {
        return (q) n0.c(q.class);
    }

    public n Ba() {
        n nVar = new n();
        o oVarCa = Ca();
        if (Ia() && !oVarCa.d() && "3".equals(oVarCa.f162237a)) {
            m2.j("MicroMsg.SubCoreJdIP6", "bizType %s, jumpWeapp update user:%s path:%s version:%d", oVarCa.f162237a, oVarCa.f162252p, oVarCa.f162253q, Integer.valueOf(oVarCa.f162254r));
            nVar.f162234a = oVarCa.f162252p;
            nVar.f162235b = oVarCa.f162253q;
            nVar.f162236c = oVarCa.f162254r;
        }
        if ("2".equals(oVarCa.f162237a)) {
            if (oVarCa.f162245i < System.currentTimeMillis() / 1000) {
                long j16 = oVarCa.f162246j;
                if (!(j16 != 0 && j16 < System.currentTimeMillis() / 1000)) {
                    m2.j("MicroMsg.SubCoreJdIP6", "bizType %s, jumpWeapp update user:%s path:%s version:%d", oVarCa.f162237a, oVarCa.f162252p, oVarCa.f162253q, Integer.valueOf(oVarCa.f162254r));
                    nVar.f162234a = oVarCa.f162252p;
                    nVar.f162235b = oVarCa.f162253q;
                    nVar.f162236c = oVarCa.f162254r;
                }
            }
        }
        if (!x8.K0(nVar.f162234a)) {
            return nVar;
        }
        n nVar2 = new n();
        nVar2.f162234a = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("JDEntranceConfigJumpWeAppUsername");
        nVar2.f162235b = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("JDEntranceConfigJumpWeAppPath");
        nVar2.f162236c = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("JDEntranceConfigJumpWeAppVersion", 0);
        return nVar2;
    }

    public o Ca() {
        if (this.f162256d == null) {
            this.f162256d = o.a();
        }
        return this.f162256d;
    }

    public boolean Fa() {
        return (x8.K0(sa()) || (x8.K0(ma()) && x8.K0(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("JDEntranceConfigJumpWeAppUsername")))) ? false : true;
    }

    public boolean Ia() {
        return "1".equals((String) n8.b().q().l(327939, ""));
    }

    public void aa() {
        n8.b().q().w(327939, "");
    }

    public void da() {
        n8.b().q().w(327938, "");
    }

    public String ma() {
        return ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("JDEntranceConfigJumpUrl");
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        ((HashMap) this.f162257e).clear();
    }

    public String sa() {
        return k2.l() ? ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("JDEntranceConfigName") : k2.m() ? ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("JDEntranceConfigNameHKTW") : ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("JDEntranceConfigNameEN");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String ya() {
        /*
            r12 = this;
            com.tencent.mm.plugin.subapp.jdbiz.o r0 = r12.Ca()
            boolean r1 = r12.Ia()
            r2 = 1
            java.lang.String r3 = ""
            if (r1 == 0) goto L3d
            boolean r1 = r0.d()
            if (r1 != 0) goto L37
            java.lang.String r1 = "3"
            java.lang.String r4 = r0.f162237a
            boolean r1 = r1.equals(r4)
            if (r1 == 0) goto L37
            java.lang.String r1 = r0.f162251o
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r1 != 0) goto L37
            java.lang.String r1 = r0.f162251o
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r3 = "MicroMsg.SubCoreJdIP6"
            java.lang.String r4 = "jumpUrl update %s"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r1)
            java.lang.String r3 = r0.f162251o
            r1 = 6
            goto L3e
        L37:
            boolean r1 = r0.f162242f
            if (r1 == 0) goto L3d
            r1 = 2
            goto L3e
        L3d:
            r1 = r2
        L3e:
            java.lang.String r4 = r0.f162237a
            java.lang.String r5 = "2"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L7b
            java.lang.String r4 = r0.f162251o
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r4)
            if (r4 != 0) goto L7b
            long r4 = r0.f162245i
            long r6 = java.lang.System.currentTimeMillis()
            r8 = 1000(0x3e8, double:4.94E-321)
            long r6 = r6 / r8
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            r5 = 0
            if (r4 >= 0) goto L60
            r4 = r2
            goto L61
        L60:
            r4 = r5
        L61:
            if (r4 == 0) goto L7b
            long r6 = r0.f162246j
            r10 = 0
            int r4 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r4 == 0) goto L75
            long r10 = java.lang.System.currentTimeMillis()
            long r10 = r10 / r8
            int r4 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r4 >= 0) goto L75
            goto L76
        L75:
            r2 = r5
        L76:
            if (r2 != 0) goto L7b
            java.lang.String r3 = r0.f162251o
            r1 = 3
        L7b:
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r0 != 0) goto L86
            java.lang.String r0 = fa(r3, r1)
            return r0
        L86:
            java.lang.String r0 = r12.ma()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.subapp.jdbiz.q.ya():java.lang.String");
    }
}
