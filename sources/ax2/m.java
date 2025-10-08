package ax2;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.app.z;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z9;
import iw1.f0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import wq4.a8;
import wq4.fz2;
import wq4.gz2;
import wq4.k06;
import wq4.p5;
import wq4.zf2;

/* loaded from: classes9.dex */
public final class m extends oi1.c {

    /* renamed from: c */
    public static boolean f10258c;

    /* renamed from: d */
    public static boolean f10259d;

    /* renamed from: h */
    public static Boolean f10263h;

    /* renamed from: a */
    public static final m f10256a = new m();

    /* renamed from: b */
    public static final o f10257b = new o();

    /* renamed from: e */
    public static Boolean f10260e = Boolean.TRUE;

    /* renamed from: f */
    public static final List f10261f = new ArrayList();

    /* renamed from: g */
    public static final Map f10262g = new LinkedHashMap();

    @Override // oi1.c, ni1.a
    public void a(fz2 activityRecord, gz2 fragmentRecord, Intent intent, long j16) {
        m mVar;
        boolean z16;
        String str;
        String str2;
        kotlin.jvm.internal.o.g(activityRecord, "activityRecord");
        kotlin.jvm.internal.o.g(fragmentRecord, "fragmentRecord");
        String str3 = !kotlin.jvm.internal.o.b("", fragmentRecord.f400414i) ? fragmentRecord.f400414i : fragmentRecord.f400409d;
        String str4 = !kotlin.jvm.internal.o.b("", fragmentRecord.f400414i) ? fragmentRecord.f400415m : fragmentRecord.f400410e;
        m2.j("MicroMsg.FinderStayTimeMonitor", activityRecord.f399513e + " : " + str3 + " : " + str4 + " onResume", null);
        String baseActivityName = activityRecord.f399523r;
        kotlin.jvm.internal.o.f(baseActivityName, "baseActivityName");
        String activityName = activityRecord.f399512d;
        kotlin.jvm.internal.o.f(activityName, "activityName");
        boolean z17 = false;
        if (kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.ui.FinderHomeAffinityUI", baseActivityName) || kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.ui.FinderHomeAffinityUI", activityName)) {
            mVar = this;
            z16 = true;
        } else {
            mVar = this;
            z16 = false;
        }
        mVar.v(z16);
        r(activityRecord, fragmentRecord, j16, true);
        Map map = xw2.h.f427964a;
        kotlin.jvm.internal.o.d(str3);
        xw2.f fVar = (xw2.f) xw2.h.f427964a.get(str3);
        if ((fVar != null ? fVar.f427961a : false) && fragmentRecord.f400419q == 0) {
            Map map2 = f10262g;
            if (!map2.containsKey(Integer.valueOf(activityRecord.f399516h))) {
                map2.put(Integer.valueOf(activityRecord.f399516h), new ArrayList());
            }
            LinkedHashMap linkedHashMap = (LinkedHashMap) map2;
            List list = (List) linkedHashMap.get(Integer.valueOf(activityRecord.f399516h));
            if (list != null) {
                list.add(fragmentRecord);
            }
            int i16 = activityRecord.f399517i;
            kotlin.jvm.internal.o.d(str4);
            int i17 = fragmentRecord.f400412g;
            String baseActivityName2 = activityRecord.f399523r;
            kotlin.jvm.internal.o.f(baseActivityName2, "baseActivityName");
            String activityName2 = activityRecord.f399512d;
            kotlin.jvm.internal.o.f(activityName2, "activityName");
            boolean z18 = kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.ui.FinderHomeAffinityUI", baseActivityName2) || kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.ui.FinderHomeAffinityUI", activityName2);
            str = str3;
            str2 = str4;
            n(i16, str3, str4, i17, true, j16, z18, intent);
            List list2 = (List) linkedHashMap.get(Integer.valueOf(activityRecord.f399516h));
            if (list2 != null && list2.isEmpty()) {
                z17 = true;
            }
            if (z17) {
                map2.remove(Integer.valueOf(activityRecord.f399516h));
            }
        } else {
            str = str3;
            str2 = str4;
        }
        int i18 = activityRecord.f399517i;
        int i19 = fragmentRecord.f400412g;
        kotlin.jvm.internal.o.d(str2);
        o(i18, i19, str, str2, true, j16, intent);
    }

    @Override // oi1.c, ni1.a
    public void b(fz2 activityRecord, Intent intent, long j16) {
        kotlin.jvm.internal.o.g(activityRecord, "activityRecord");
        t(true, activityRecord, j16);
    }

    @Override // oi1.c, ni1.a
    public void c(fz2 activityRecord, gz2 fragmentRecord, Intent intent, long j16) {
        kotlin.jvm.internal.o.g(activityRecord, "activityRecord");
        kotlin.jvm.internal.o.g(fragmentRecord, "fragmentRecord");
        String str = null;
        m2.j("MicroMsg.FinderStayTimeMonitor", activityRecord.f399513e + " : " + fragmentRecord.f400410e + " : " + fragmentRecord.f400415m + " onPause", null);
        yw2.b bVar = yw2.b.f440082a;
        int i16 = activityRecord.f399517i;
        int i17 = fragmentRecord.f400412g;
        String fragmentSimpleName = fragmentRecord.f400410e;
        kotlin.jvm.internal.o.f(fragmentSimpleName, "fragmentSimpleName");
        bVar.d(i16, i17, fragmentSimpleName, j16);
        switch (activityRecord.f399518m) {
            case 1:
                str = "on_create";
                break;
            case 2:
                str = "on_start";
                break;
            case 3:
                str = "on_resume";
                break;
            case 4:
                str = "on_pause";
                break;
            case 5:
                str = "on_stop";
                break;
            case 6:
                str = "on_destroy";
                break;
            case 7:
                str = "on_new_intent";
                break;
            case 8:
                str = "on_save_state";
                break;
            case 9:
                str = "on_finish";
                break;
            case 10:
                str = "on_move_to_back";
                break;
        }
        if (kotlin.jvm.internal.o.b(str, "on_resume")) {
            r(activityRecord, fragmentRecord, j16, false);
        }
    }

    @Override // oi1.c, ni1.a
    public void d(fz2 activityRecord, Intent intent, long j16) {
        kotlin.jvm.internal.o.g(activityRecord, "activityRecord");
        u(activityRecord, j16);
        m2.j("MicroMsg.FinderStayTimeMonitor", activityRecord.f399513e + " destroy", null);
    }

    @Override // oi1.c, ni1.a
    public void e(fz2 activityRecord, Intent intent, long j16) {
        kotlin.jvm.internal.o.g(activityRecord, "activityRecord");
        xw2.i iVar = xw2.i.f427966a;
        String str = z.f51272c;
        kotlin.jvm.internal.o.f(str, "getProcessName(...)");
        k06 k06VarB = iVar.b(str);
        if (k06VarB != null && kotlin.jvm.internal.o.b(k06VarB.f402796e.f399512d, activityRecord.f399512d)) {
            String str2 = z.f51272c;
            kotlin.jvm.internal.o.f(str2, "getProcessName(...)");
            iVar.c(str2);
            m2.j("MicroMsg.FinderStayTimeMonitor", "stopActivity " + activityRecord.f399513e + " stop process = " + z.f51272c + " remove info", null);
        }
        m2.j("MicroMsg.FinderStayTimeMonitor", "onActivityStop " + activityRecord.f399513e + " process = " + z.f51272c, null);
    }

    @Override // oi1.c, ni1.a
    public void f(fz2 activityRecord, Intent intent, long j16) {
        kotlin.jvm.internal.o.g(activityRecord, "activityRecord");
        m2.j("MicroMsg.FinderStayTimeMonitor", "onActivityPause " + activityRecord.f399513e + " process = " + z.f51272c, null);
        yw2.b bVar = yw2.b.f440082a;
        int i16 = activityRecord.f399517i;
        int i17 = activityRecord.f399516h;
        String activitySimpleName = activityRecord.f399513e;
        kotlin.jvm.internal.o.f(activitySimpleName, "activitySimpleName");
        bVar.d(i16, i17, activitySimpleName, j16);
    }

    @Override // oi1.c, ni1.a
    public void g(fz2 activityRecord, Intent intent, long j16) {
        kotlin.jvm.internal.o.g(activityRecord, "activityRecord");
        Map map = xw2.h.f427964a;
        String activityName = activityRecord.f399512d;
        kotlin.jvm.internal.o.f(activityName, "activityName");
        xw2.f fVar = (xw2.f) xw2.h.f427964a.get(activityName);
        if (fVar != null ? fVar.f427961a : false) {
            int i16 = activityRecord.f399517i;
            String activityName2 = activityRecord.f399512d;
            kotlin.jvm.internal.o.f(activityName2, "activityName");
            String activitySimpleName = activityRecord.f399513e;
            kotlin.jvm.internal.o.f(activitySimpleName, "activitySimpleName");
            int i17 = activityRecord.f399516h;
            String baseActivityName = activityRecord.f399523r;
            kotlin.jvm.internal.o.f(baseActivityName, "baseActivityName");
            String activityName3 = activityRecord.f399512d;
            kotlin.jvm.internal.o.f(activityName3, "activityName");
            n(i16, activityName2, activitySimpleName, i17, false, j16, kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.ui.FinderHomeAffinityUI", baseActivityName) || kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.ui.FinderHomeAffinityUI", activityName3), intent);
        }
        m2.j("MicroMsg.FinderStayTimeMonitor", activityRecord.f399513e + " in stack", null);
    }

    @Override // oi1.c, ni1.a
    public void h(fz2 activityRecord, Intent intent, long j16) {
        kotlin.jvm.internal.o.g(activityRecord, "activityRecord");
        u(activityRecord, j16);
        m2.j("MicroMsg.FinderStayTimeMonitor", activityRecord.f399513e + " out stack", null);
    }

    @Override // oi1.c, ni1.a
    public void i(fz2 activityRecord, Intent intent, long j16) {
        kotlin.jvm.internal.o.g(activityRecord, "activityRecord");
        t(false, activityRecord, j16);
    }

    @Override // oi1.c, ni1.a
    public void j(fz2 activityRecord, Intent intent, long j16) {
        kotlin.jvm.internal.o.g(activityRecord, "activityRecord");
        k kVar = k.f10240a;
        String activityName = activityRecord.f399512d;
        kotlin.jvm.internal.o.f(activityName, "activityName");
        if (!kVar.a(activityName)) {
            String baseActivityName = activityRecord.f399523r;
            kotlin.jvm.internal.o.f(baseActivityName, "baseActivityName");
            if (!kVar.a(baseActivityName)) {
                return;
            }
        }
        m2.j("MicroMsg.FinderPageEnterMonitor", "onActivityNewIntent name : " + activityRecord.f399513e + ", taskId =  " + activityRecord.f399517i + " isInFinderTask = " + f10256a.s(), null);
        k.f10245f = Boolean.TRUE;
    }

    @Override // ni1.a
    public void k(fz2 fromActivityRecord, fz2 toActivityRecord, boolean z16, Intent intent, long j16) {
        kotlin.jvm.internal.o.g(fromActivityRecord, "fromActivityRecord");
        kotlin.jvm.internal.o.g(toActivityRecord, "toActivityRecord");
        m2.j("MicroMsg.FinderStayTimeMonitor", fromActivityRecord.f399513e + " -> " + toActivityRecord.f399513e + " isCreateStack = " + z16, null);
        k kVar = k.f10240a;
        m2.j("MicroMsg.FinderPageEnterMonitor", "onStackChange " + fromActivityRecord.f399513e + " -> " + toActivityRecord.f399513e + " isCreateStack = " + z16, null);
        k.f10246g = Boolean.valueOf(z16);
        yw2.b bVar = yw2.b.f440082a;
        if (bVar.c()) {
            com.tencent.wechat.aff.data_report.c cVar = new com.tencent.wechat.aff.data_report.c();
            cVar.f202682d = fromActivityRecord.f399513e;
            cVar.f202684f = fromActivityRecord.f399516h;
            cVar.f202685g = fromActivityRecord.f399517i;
            cVar.f202686h = j16;
            com.tencent.wechat.aff.data_report.c cVar2 = new com.tencent.wechat.aff.data_report.c();
            cVar2.f202682d = toActivityRecord.f399513e;
            cVar2.f202684f = toActivityRecord.f399516h;
            cVar2.f202685g = toActivityRecord.f399517i;
            cVar2.f202686h = j16;
            com.tencent.wechat.aff.data_report.b bVarA = bVar.a();
            if (bVarA != null) {
                bVarA.a(cVar, cVar2, z16);
            }
            m2.j("MicroMsg.AffFinderReport", "onChangeStack: fromActivityRecord: " + fromActivityRecord + ", toActivityRecord: " + toActivityRecord + ", timestamp: " + j16 + ", isCreateStack: " + z16 + ", intent: null", null);
        }
    }

    @Override // oi1.c, ni1.a
    public void l(fz2 activityRecord, Intent intent, long j16) {
        kotlin.jvm.internal.o.g(activityRecord, "activityRecord");
        if (!a3.q()) {
            xw2.i iVar = xw2.i.f427966a;
            String str = a3.f181961b;
            kotlin.jvm.internal.o.f(str, "getMainProcessName(...)");
            f10258c = iVar.b(str) != null;
        }
        String baseActivityName = activityRecord.f399523r;
        kotlin.jvm.internal.o.f(baseActivityName, "baseActivityName");
        String activityName = activityRecord.f399512d;
        kotlin.jvm.internal.o.f(activityName, "activityName");
        v(kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.ui.FinderHomeAffinityUI", baseActivityName) || kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.ui.FinderHomeAffinityUI", activityName));
        k kVar = k.f10240a;
        if (f10256a.s()) {
            m2.j("MicroMsg.FinderPageEnterMonitor", "onActivityResume name : " + activityRecord.f399513e + ", taskId =  " + activityRecord.f399517i, null);
            if (!k.f10247h) {
                Boolean bool = k.f10253n;
                Boolean bool2 = Boolean.TRUE;
                if (kotlin.jvm.internal.o.b(bool, bool2)) {
                    String str2 = activityRecord.f399512d;
                    xw2.e[] eVarArr = xw2.e.f427960d;
                    kVar.b(str2, 8, null);
                } else if (kotlin.jvm.internal.o.b(k.f10246g, bool2)) {
                    if (k.f10252m != null) {
                        String str3 = activityRecord.f399512d;
                        xw2.e[] eVarArr2 = xw2.e.f427960d;
                        kVar.b(str3, 2, null);
                    } else {
                        String str4 = activityRecord.f399512d;
                        xw2.e[] eVarArr3 = xw2.e.f427960d;
                        kVar.b(str4, 1, null);
                    }
                } else if (kotlin.jvm.internal.o.b(k.f10246g, Boolean.FALSE)) {
                    if (kotlin.jvm.internal.o.b(k.f10244e, bool2) && kotlin.jvm.internal.o.b(k.f10245f, bool2)) {
                        String str5 = activityRecord.f399512d;
                        xw2.e[] eVarArr4 = xw2.e.f427960d;
                        kVar.b(str5, 3, null);
                    } else {
                        String str6 = activityRecord.f399512d;
                        xw2.e[] eVarArr5 = xw2.e.f427960d;
                        kVar.b(str6, 4, null);
                    }
                } else if (kotlin.jvm.internal.o.b(k.f10244e, bool2)) {
                    String str7 = activityRecord.f399512d;
                    xw2.e[] eVarArr6 = xw2.e.f427960d;
                    kVar.b(str7, 5, null);
                } else {
                    String str8 = activityRecord.f399512d;
                    xw2.e[] eVarArr7 = xw2.e.f427960d;
                    kVar.b(str8, 1, null);
                }
                k.f10244e = null;
                k.f10245f = null;
            }
        } else {
            k.f10247h = false;
            xw2.e[] eVarArr8 = xw2.e.f427960d;
            k.f10241b = 2;
        }
        String activityName2 = activityRecord.f399512d;
        kotlin.jvm.internal.o.f(activityName2, "activityName");
        if (!kVar.a(activityName2)) {
            k.f10245f = null;
        }
        k.f10246g = null;
        int i16 = activityRecord.f399517i;
        int i17 = activityRecord.f399516h;
        String activityName3 = activityRecord.f399512d;
        kotlin.jvm.internal.o.f(activityName3, "activityName");
        String activitySimpleName = activityRecord.f399513e;
        kotlin.jvm.internal.o.f(activitySimpleName, "activitySimpleName");
        o(i16, i17, activityName3, activitySimpleName, false, j16, intent);
        m2.j("MicroMsg.FinderStayTimeMonitor", "onActivityResume " + activityRecord.f399513e + " process = " + z.f51272c, null);
    }

    @Override // oi1.c, ni1.a
    public void m(fz2 fz2Var, Intent intent, long j16) {
        r4 r4VarH;
        kotlin.jvm.internal.o.g(intent, "intent");
        ComponentName component = intent.getComponent();
        if (component != null) {
            Map map = xw2.h.f427964a;
            String className = component.getClassName();
            kotlin.jvm.internal.o.f(className, "getClassName(...)");
            if (!xw2.h.f427965b.contains(className)) {
                fz2 fz2Var2 = new fz2();
                fz2Var2.f399512d = component.getClassName();
                fz2Var2.f399513e = component.getShortClassName();
                fz2Var2.f399519n = j16;
                String str = z.f51272c;
                kotlin.jvm.internal.o.f(str, "getProcessName(...)");
                try {
                    String str2 = str + "_finderReportStartActivityKey";
                    int iM = qy1.d.g().m();
                    if (iM == 0) {
                        r4VarH = null;
                    } else {
                        r4VarH = r4.H(iM + "_FinderReportInfoMap");
                    }
                    if (r4VarH != null) {
                        if (fz2Var != null) {
                            k06 k06Var = new k06();
                            k06Var.f402795d = fz2Var;
                            k06Var.f402796e = fz2Var2;
                            k06Var.f402797f = j16;
                            r4VarH.D(str2, k06Var.toByteArray());
                        } else {
                            r4VarH.remove(str2);
                        }
                    }
                } catch (Exception e16) {
                    m2.e("MicroMsg.FinderReportUtils", "updateStartActivityInfo err " + e16.getMessage(), null);
                }
            }
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(fz2Var != null ? fz2Var.f399513e : null);
        sb6.append(" process = ");
        sb6.append(z.f51272c);
        sb6.append(" update info toActivity = ");
        sb6.append(component != null ? component.getShortClassName() : null);
        m2.j("MicroMsg.FinderStayTimeMonitor", sb6.toString(), null);
    }

    public final void n(int i16, String pageName, String pageSimpleName, int i17, boolean z16, long j16, boolean z17, Intent intent) {
        yw2.b bVar = yw2.b.f440082a;
        kotlin.jvm.internal.o.g(pageName, "pageName");
        kotlin.jvm.internal.o.g(pageSimpleName, "pageSimpleName");
        if (bVar.c()) {
            String strB = bVar.b(intent, z17);
            com.tencent.wechat.aff.data_report.b bVarA = bVar.a();
            if (bVarA != null) {
                com.tencent.wechat.aff.data_report.c cVar = new com.tencent.wechat.aff.data_report.c();
                cVar.f202682d = pageSimpleName;
                cVar.f202684f = i17;
                cVar.f202685g = i16;
                cVar.f202686h = j16;
                cVar.f202687i = com.tencent.wechat.aff.data_report.a.SESSION_OUT;
                cVar.f202688m = strB;
                bVarA.g(cVar);
            }
            m2.j("MicroMsg.AffFinderReport", "onPushStack: taskId: " + i16 + ", pageName: " + pageName + ", pageSimpleName: " + pageSimpleName + ", pageHC: " + i17 + ", isFragment: " + z16 + ", timestamp: " + j16 + ", isInFinderHomeTask: " + z17 + ", intent: " + intent, null);
        }
        v(z17);
    }

    public final void o(int i16, int i17, String targetPageName, String targetSimpleName, boolean z16, long j16, Intent intent) {
        String stringExtra;
        boolean zQ = a3.q();
        m mVar = f10256a;
        if (zQ || f10258c) {
            yw2.b bVar = yw2.b.f440082a;
            boolean zS = s();
            kotlin.jvm.internal.o.g(targetPageName, "targetPageName");
            kotlin.jvm.internal.o.g(targetSimpleName, "targetSimpleName");
            if (bVar.c()) {
                String strB = bVar.b(intent, zS);
                if (a3.q()) {
                    com.tencent.wechat.aff.data_report.b bVarA = bVar.a();
                    if (bVarA != null) {
                        com.tencent.wechat.aff.data_report.c cVar = new com.tencent.wechat.aff.data_report.c();
                        cVar.f202682d = targetSimpleName;
                        cVar.f202684f = i17;
                        cVar.f202686h = j16;
                        Map map = xw2.h.f427964a;
                        xw2.f fVar = (xw2.f) xw2.h.f427964a.get(targetPageName);
                        cVar.f202687i = fVar != null ? fVar.f427962b : false ? com.tencent.wechat.aff.data_report.a.PAGE_OUT : com.tencent.wechat.aff.data_report.a.DEFAULT;
                        cVar.f202688m = strB;
                        cVar.f202685g = i16;
                        k kVar = k.f10240a;
                        cVar.f202689n = k.f10247h ? k.f10241b : 0;
                        cVar.f202690o = mVar.s() ? k.f10242c : 0;
                        cVar.f202692q = "";
                        cVar.f202691p = mVar.s();
                        bVarA.d(cVar);
                    }
                    m2.j("MicroMsg.AffFinderReport", "onPageAppear: taskId: " + i16 + ", targetPageHC: " + i17 + ", targetPageName: " + targetPageName + ", targetSimpleName: " + targetSimpleName + ", timestamp: " + j16 + ", isInFinderHomeTask: " + zS + ", intent: " + intent, null);
                } else {
                    String str = z9.f182649a;
                    Bundle bundle = new Bundle();
                    p5 p5Var = new p5();
                    p5Var.f407086d = targetSimpleName;
                    p5Var.f407093n = targetPageName;
                    p5Var.f407088f = i17;
                    p5Var.f407090h = j16;
                    p5Var.f407091i = strB;
                    p5Var.f407089g = i16;
                    p5Var.f407092m = true;
                    bundle.putByteArray("finderReportAffFinderTask", p5Var.toByteArray());
                    d0.f(str, bundle, yw2.a.class);
                }
            }
        }
        if (a3.q()) {
            return;
        }
        zf2 zf2Var = new zf2();
        zf2Var.f415969d = targetPageName;
        zf2Var.f415976n = i17;
        zf2Var.f415970e = j16;
        k kVar2 = k.f10240a;
        zf2Var.f415972g = k.f10247h ? k.f10241b : 0;
        zf2Var.f415977o = z16;
        xw2.g[] gVarArr = xw2.g.f427963d;
        zf2Var.f415974i = 0;
        if (intent == null || (stringExtra = intent.getStringExtra("finder_extraInfo_key")) == null) {
            stringExtra = "";
        }
        zf2Var.f415979q = stringExtra;
        ((mz.m) ((nz.r) n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        zf2Var.f415980r = strC;
        ((mz.m) ((nz.r) n0.c(nz.r.class))).getClass();
        String strD = fx1.b.d();
        zf2Var.f415981s = strD != null ? strD : "";
        zf2Var.f415978p = targetSimpleName;
        zf2Var.f415982t = mVar.s();
        zf2Var.f415983u = ((by1.g) ((f0) n0.c(f0.class))).ya();
        ((mz.m) ((nz.r) n0.c(nz.r.class))).getClass();
        zf2Var.f415984v = ay1.c.g().e();
        zf2Var.f415985w = false;
        ((ArrayList) f10261f).add(zf2Var);
    }

    public final void p(fz2 fz2Var, long j16) {
        String str = z.f51272c;
        m2.j("MicroMsg.FinderStayTimeMonitor", "onAppIn " + str + ' ' + fz2Var.f399513e + ' ' + j16, null);
        if (kotlin.jvm.internal.o.b(str, fz2Var.f399522q)) {
            f10260e = Boolean.TRUE;
        }
        k kVar = k.f10240a;
        m2.j("MicroMsg.FinderPageEnterMonitor", "onAppIn name : " + fz2Var.f399513e + ", taskId =  " + fz2Var.f399517i + " isInFinderTask = " + f10256a.s(), null);
        k.f10244e = Boolean.TRUE;
        SystemClock.elapsedRealtime();
        yw2.b bVar = yw2.b.f440082a;
        if (bVar.c()) {
            com.tencent.wechat.aff.data_report.b bVarA = bVar.a();
            if (bVarA != null) {
                com.tencent.wechat.aff.data_report.c cVar = new com.tencent.wechat.aff.data_report.c();
                cVar.f202682d = fz2Var.f399513e;
                cVar.f202684f = fz2Var.f399516h;
                cVar.f202685g = fz2Var.f399517i;
                cVar.f202686h = j16;
                bVarA.b(cVar);
            }
            m2.j("MicroMsg.AffFinderReport", "onAppIn: activityRecord: " + fz2Var + ", timestamp: " + j16, null);
        }
    }

    public final void q(fz2 fz2Var, long j16, String str) {
        String str2 = z.f51272c;
        m2.j("MicroMsg.FinderStayTimeMonitor", "appOut " + str2 + ' ' + fz2Var.f399513e + ' ' + j16, null);
        xw2.i iVar = xw2.i.f427966a;
        if (iVar.b(str) != null) {
            f10260e = null;
            iVar.c(str);
            m2.j("MicroMsg.FinderStayTimeMonitor", "app out " + fz2Var.f399513e + " process = " + str2 + " remove info", null);
            return;
        }
        if (kotlin.jvm.internal.o.b(str2, fz2Var.f399522q) || f10260e == null) {
            m2.j("MicroMsg.FinderStayTimeMonitor", "report 1 ", null);
            kotlin.jvm.internal.o.d(str2);
            iVar.c(str2);
            Boolean bool = Boolean.FALSE;
            f10260e = bool;
            k kVar = k.f10240a;
            m2.j("MicroMsg.FinderPageEnterMonitor", "onAppOut name : " + fz2Var.f399513e + ", taskId =  " + fz2Var.f399517i + " isInFinderTask = " + f10256a.s(), null);
            k.f10244e = bool;
            k.f10247h = false;
            yw2.b bVar = yw2.b.f440082a;
            if (bVar.c()) {
                com.tencent.wechat.aff.data_report.b bVarA = bVar.a();
                if (bVarA != null) {
                    com.tencent.wechat.aff.data_report.c cVar = new com.tencent.wechat.aff.data_report.c();
                    cVar.f202682d = fz2Var.f399513e;
                    cVar.f202684f = fz2Var.f399516h;
                    cVar.f202685g = fz2Var.f399517i;
                    cVar.f202686h = j16;
                    bVarA.c(cVar);
                }
                m2.j("MicroMsg.AffFinderReport", "onAppOut: activityRecord: " + fz2Var + ", timestamp: " + j16, null);
            }
        }
    }

    public final void r(fz2 fz2Var, gz2 gz2Var, long j16, boolean z16) {
        List list = (List) ((LinkedHashMap) f10262g).get(Integer.valueOf(fz2Var.f399516h));
        if (list != null) {
            ListIterator listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                gz2 gz2Var2 = (gz2) listIterator.previous();
                if ((gz2Var2.f400412g == gz2Var.f400412g && z16) || gz2Var2.f400419q < gz2Var.f400419q) {
                    return;
                }
                String str = !kotlin.jvm.internal.o.b("", gz2Var.f400414i) ? gz2Var2.f400414i : gz2Var2.f400409d;
                yw2.b bVar = yw2.b.f440082a;
                int i16 = gz2Var2.f400412g;
                kotlin.jvm.internal.o.d(str);
                bVar.e(i16, str, fz2Var.f399517i, j16, null);
                listIterator.remove();
            }
        }
    }

    public final boolean s() {
        r4 r4VarH;
        if (a3.q()) {
            return f10259d;
        }
        try {
            int iM = qy1.d.g().m();
            if (iM == 0) {
                r4VarH = null;
            } else {
                r4VarH = r4.H(iM + "_FinderReportInfoMap");
            }
            if (r4VarH != null) {
                return r4VarH.h("isInFinderTask");
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.FinderReportUtils", "isInFinderTask err " + e16.getMessage(), null);
        }
        return false;
    }

    public final void t(boolean z16, fz2 fz2Var, long j16) {
        String str = z.f51272c;
        if (a3.q()) {
            m2.j("MicroMsg.FinderStayTimeMonitor", "on App in : " + z16, null);
            if (z16) {
                p(fz2Var, j16);
                return;
            } else {
                kotlin.jvm.internal.o.d(str);
                q(fz2Var, j16, str);
                return;
            }
        }
        String str2 = z9.f182649a;
        Bundle bundle = new Bundle();
        a8 a8Var = new a8();
        a8Var.f394516e = fz2Var;
        a8Var.f394518g = z16;
        a8Var.f394517f = j16;
        a8Var.f394515d = str;
        if (!z16) {
            LinkedList linkedList = a8Var.f394519h;
            List list = f10261f;
            linkedList.addAll(list);
            ((ArrayList) list).clear();
        }
        bundle.putByteArray("finderReportAppProcessEvent", a8Var.toByteArray());
        d0.f(str2, bundle, l.class);
    }

    public final void u(fz2 fz2Var, long j16) {
        List list = (List) ((LinkedHashMap) f10262g).get(Integer.valueOf(fz2Var.f399516h));
        yw2.b bVar = yw2.b.f440082a;
        if (list != null) {
            ListIterator listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                gz2 gz2Var = (gz2) listIterator.previous();
                String str = !kotlin.jvm.internal.o.b("", gz2Var.f400414i) ? gz2Var.f400414i : gz2Var.f400409d;
                int i16 = gz2Var.f400412g;
                kotlin.jvm.internal.o.d(str);
                bVar.e(i16, str, fz2Var.f399517i, j16, null);
            }
        }
        int i17 = fz2Var.f399516h;
        String activityName = fz2Var.f399512d;
        kotlin.jvm.internal.o.f(activityName, "activityName");
        bVar.e(i17, activityName, fz2Var.f399517i, j16, null);
    }

    public final void v(boolean z16) {
        r4 r4VarH;
        if (!a3.q() || z16 == f10259d) {
            return;
        }
        f10259d = z16;
        try {
            int iM = qy1.d.g().m();
            if (iM == 0) {
                r4VarH = null;
            } else {
                r4VarH = r4.H(iM + "_FinderReportInfoMap");
            }
            if (r4VarH != null) {
                r4VarH.C("isInFinderTask", z16);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.FinderReportUtils", "updateInFinderTaskInfo err " + e16.getMessage(), null);
        }
    }
}
