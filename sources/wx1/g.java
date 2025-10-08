package wx1;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import wq4.ks4;
import wq4.ls4;
import wq4.ms4;
import wq4.ns4;

/* loaded from: classes14.dex */
public final class g {

    /* renamed from: h, reason: collision with root package name */
    public static final f f417870h = new f(null);

    /* renamed from: i, reason: collision with root package name */
    public static String f417871i = "";

    /* renamed from: j, reason: collision with root package name */
    public static boolean f417872j;

    /* renamed from: a, reason: collision with root package name */
    public vx1.g f417873a;

    /* renamed from: b, reason: collision with root package name */
    public String f417874b;

    /* renamed from: c, reason: collision with root package name */
    public String f417875c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f417876d;

    /* renamed from: e, reason: collision with root package name */
    public String f417877e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f417878f = "";

    /* renamed from: g, reason: collision with root package name */
    public int f417879g;

    public final String a() {
        ks4 ks4VarE;
        String lastSessionId;
        int i16;
        if (!this.f417876d || (ks4VarE = cy1.c.e()) == null) {
            return null;
        }
        f fVar = f417870h;
        if (fVar.a(ks4VarE.f403415o, ks4VarE.f403410g) && (i16 = ks4VarE.f403411h) != -1) {
            return com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.f94238a.d(i16);
        }
        if (!fVar.d(ks4VarE.f403415o) || (lastSessionId = ks4VarE.f403422v) == null) {
            return com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.f94238a.c();
        }
        com.tencent.mm.plugin.expt.hellhound.ext.session.config.b bVar = com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.f94238a;
        o.f(lastSessionId, "lastSessionId");
        return bVar.a(lastSessionId);
    }

    public final boolean b(ls4 ls4Var) {
        if (com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.f94238a.j()) {
            return ls4Var != null && this.f417876d && e.b(ls4Var.f404370e);
        }
        if (ls4Var != null) {
            return this.f417876d && f417870h.b(ls4Var.f404370e);
        }
        return false;
    }

    public final void c(Activity activity, long j16) {
        String strH;
        boolean z16;
        if (activity == null) {
            return;
        }
        String name = activity.getClass().getName();
        ux1.i iVar = ux1.o.f376758a;
        if (ux1.o.I.contains(name) && this.f417875c == null && (strH = fx1.b.h(name)) != null) {
            int iHashCode = activity.hashCode();
            String stringExtra = activity.getIntent().getStringExtra("key_extra_info");
            if (stringExtra == null) {
                stringExtra = "";
            }
            rz.m.f350841a = stringExtra;
            m2.j("HABBYGE-MALI.FinderShareStatistics", "onActivityCreateV1, sPage=" + strH + ", hashCode=" + iHashCode, null);
            i iVar2 = j.f417889a;
            boolean z17 = true;
            if (iVar2.g(strH, iHashCode) == null) {
                ls4 ls4Var = new ls4();
                ls4Var.f404369d = by1.g.aa().ya();
                ls4Var.f404370e = strH;
                ls4Var.f404371f = iHashCode;
                ls4Var.f404373h = j16;
                ls4Var.f404376n = com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.f94238a.c();
                ux1.j[] jVarArr = ux1.j.f376747d;
                ls4Var.f404377o = 2;
                ls4Var.f404379q = stringExtra;
                synchronized (iVar2) {
                    ns4 ns4VarA = iVar2.a();
                    if (ns4VarA == null) {
                        ns4VarA = new ns4();
                    }
                    String str = ls4Var.f404370e + ls4Var.f404371f;
                    LinkedList map = ns4VarA.f405983d;
                    o.f(map, "map");
                    Iterator it = map.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z16 = false;
                            break;
                        } else if (o.b(str, ((ms4) it.next()).f405126d)) {
                            z16 = true;
                            break;
                        }
                    }
                    if (!z16) {
                        ms4 ms4Var = new ms4();
                        ms4Var.f405126d = str;
                        ms4Var.f405127e = ls4Var;
                        ns4VarA.f405983d.add(ms4Var);
                        iVar2.c(ns4VarA);
                    }
                }
                m2.j("HABBYGE-MALI.FinderShareStatistics", "onActivityCreateV1, YES, sPage=" + strH + ", hashCode=" + iHashCode, null);
            }
            String str2 = rz.m.f350841a;
            m2.j("HABBYGE-MALI.FinderShareStatistics", "onActivityCreateV2, sPage=" + strH + ", hashCode=" + iHashCode, null);
            i iVar3 = j.f417889a;
            if (iVar3.h(strH, iHashCode) == null) {
                ls4 ls4Var2 = new ls4();
                ls4Var2.f404369d = by1.g.aa().ya();
                ls4Var2.f404370e = strH;
                ls4Var2.f404371f = iHashCode;
                ls4Var2.f404373h = j16;
                ls4Var2.f404376n = com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.f94238a.c();
                ux1.j[] jVarArr2 = ux1.j.f376747d;
                ls4Var2.f404377o = 1;
                ls4Var2.f404379q = str2;
                synchronized (iVar3) {
                    ns4 ns4VarB = iVar3.b();
                    if (ns4VarB == null) {
                        ns4VarB = new ns4();
                    }
                    String str3 = ls4Var2.f404370e + ls4Var2.f404371f;
                    LinkedList map2 = ns4VarB.f405983d;
                    o.f(map2, "map");
                    Iterator it5 = map2.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            z17 = false;
                            break;
                        } else if (o.b(str3, ((ms4) it5.next()).f405126d)) {
                            break;
                        }
                    }
                    if (!z17) {
                        ms4 ms4Var2 = new ms4();
                        ms4Var2.f405126d = str3;
                        ms4Var2.f405127e = ls4Var2;
                        ns4VarB.f405983d.add(ms4Var2);
                        iVar3.d(ns4VarB);
                    }
                }
                m2.j("HABBYGE-MALI.FinderShareStatistics", "onActivityCreateV2, YES, sPage=" + strH + ", hashCode=" + iHashCode, null);
                this.f417875c = strH;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(java.lang.String r22, int r23, long r24, java.lang.String r26) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wx1.g.d(java.lang.String, int, long, java.lang.String):void");
    }

    public final void e(String str, int i16, long j16, String str2) {
        m2.j("HABBYGE-MALI.FinderShareStatistics", "onFinishActivityV2: sPage=" + str + ", hashCode=" + i16 + ", enterSourceInfo=" + str2, null);
        i iVar = j.f417889a;
        ls4 ls4VarH = iVar.h(str, i16);
        if (ls4VarH == null) {
            return;
        }
        m2.j("HABBYGE-MALI.FinderShareStatistics", "onFinishActivityV2: compare, " + ls4VarH.f404370e + " == " + str + ", " + ls4VarH.f404371f + " == " + i16, null);
        ls4VarH.f404374i = j16;
        ls4VarH.f404372g = j16 - ls4VarH.f404373h;
        ls4VarH.f404375m = fx1.b.d();
        ux1.j[] jVarArr = ux1.j.f376747d;
        boolean z16 = true;
        ls4VarH.f404377o = 1;
        ls4VarH.f404380r = str2;
        String strA = a();
        if (strA != null) {
            ls4VarH.f404376n = strA;
        }
        vx1.f.f387077a.a(f(ls4VarH, 1));
        synchronized (iVar) {
            if (str != null) {
                ns4 ns4VarB = iVar.b();
                if (ns4VarB != null) {
                    String str3 = str + i16;
                    LinkedList map = ns4VarB.f405983d;
                    o.f(map, "map");
                    Iterator it = map.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z16 = false;
                            break;
                        }
                        ms4 ms4Var = (ms4) it.next();
                        if (o.b(str3, ms4Var.f405126d)) {
                            ns4VarB.f405983d.remove(ms4Var);
                            break;
                        }
                    }
                    if (z16) {
                        if (ns4VarB.f405983d.isEmpty()) {
                            gx1.c.d("hell_pge_sttics_d_3", new byte[0]);
                        } else {
                            iVar.d(ns4VarB);
                        }
                    }
                }
            }
        }
        m2.j("HABBYGE-MALI.FinderShareStatistics", "onFinishActivityV2: report, " + str + ", " + i16, null);
    }

    public final vx1.g f(ls4 ls4Var, int i16) {
        vx1.g gVar = new vx1.g(null, null, 0L, 0L, 0L, null, null, 0, false, null, null, null, false, 0, false, 0, 0, null, 262143, null);
        gVar.f387078a = ls4Var.f404369d;
        String str = ls4Var.f404370e;
        gVar.f387079b = str;
        if (o.b(str, "FinderTopicFeedUI")) {
            ux1.i iVar = ux1.o.f376758a;
            int i17 = ux1.o.K;
            ux1.l[] lVarArr = ux1.l.f376749d;
            gVar.f387086i = i17 == 2;
        } else {
            gVar.f387086i = false;
        }
        gVar.f387080c = ls4Var.f404372g;
        gVar.f387081d = ls4Var.f404373h;
        gVar.f387082e = ls4Var.f404374i;
        gVar.f387083f = ls4Var.f404375m;
        gVar.f387084g = ls4Var.f404376n;
        gVar.f387085h = i16;
        gVar.f387087j = ls4Var.f404379q;
        gVar.f387088k = ls4Var.f404380r;
        gVar.f387094q = ls4Var.f404371f;
        return gVar;
    }
}
