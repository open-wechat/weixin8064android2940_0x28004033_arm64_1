package ay1;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.autogen.events.SessionChangeEvent;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MoreTabUI;
import cy1.i;
import cy1.j;
import cy1.k;
import cy1.m;
import dl.rt;
import fy1.h;
import hx1.e;
import hy1.g;
import iw1.c0;
import iw1.e0;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.jvm.internal.o;
import lx1.d;
import mx1.l;
import ph5.n0;
import ux1.y;
import wq4.a2;
import wq4.es4;
import wq4.fs4;
import wq4.ks4;
import wq4.ku3;
import wq4.ou2;
import wq4.po5;
import wq4.q96;
import wq4.rm3;
import wq4.sm3;
import wq4.sw2;
import wq4.um3;
import wq4.uw2;
import wq4.w1;
import wq4.wo5;
import wx1.f;

/* loaded from: classes14.dex */
public final class c {

    /* renamed from: q */
    public static c f10294q;

    /* renamed from: i */
    public b f10303i;

    /* renamed from: c */
    public String f10297c = null;

    /* renamed from: d */
    public int f10298d = 0;

    /* renamed from: e */
    public int f10299e = 0;

    /* renamed from: f */
    public boolean f10300f = false;

    /* renamed from: g */
    public int f10301g = 0;

    /* renamed from: h */
    public int f10302h = 0;

    /* renamed from: j */
    public int f10304j = -1;

    /* renamed from: k */
    public int f10305k = -1;

    /* renamed from: l */
    public long f10306l = -1;

    /* renamed from: m */
    public boolean f10307m = false;

    /* renamed from: n */
    public boolean f10308n = false;

    /* renamed from: o */
    public ks4 f10309o = null;

    /* renamed from: p */
    public ks4 f10310p = null;

    /* renamed from: a */
    public final hy1.c f10295a = new hy1.c();

    /* renamed from: b */
    public final g f10296b = new g();

    public c() {
        if (fx1.b.o()) {
            i.e();
        }
    }

    public static c g() {
        if (f10294q == null) {
            synchronized (c.class) {
                if (f10294q == null) {
                    f10294q = new c();
                }
            }
        }
        return f10294q;
    }

    public static String h(a2 a2Var, a2 a2Var2) {
        if (a2Var != null && !TextUtils.isEmpty(a2Var.f394366h)) {
            m2.j("HABBYGE-MALI.HellSessionMonitor", "getLastPageName, curAR.lastPageName: %s", a2Var.f394366h);
            return a2Var.f394366h;
        }
        String strH = null;
        String strH2 = (a2Var2 == null || (TextUtils.isEmpty(a2Var2.f394365g) && TextUtils.isEmpty(a2Var2.f394366h))) ? null : fx1.b.h(a2Var2.f394365g);
        if (!TextUtils.isEmpty(strH2)) {
            m2.j("HABBYGE-MALI.HellSessionMonitor", "getLastPageName, lnARA, lastPageName: %s", strH2);
            return strH2;
        }
        w1 w1VarA = ((d) lx1.c.a().f301258a).a();
        if (w1VarA != null && !w1VarA.f413056p.equals("")) {
            strH = w1VarA.f413056p;
        }
        m2.j("HABBYGE-MALI.HellSessionMonitor", "getLastPageName, lastPageName-1: %s", strH);
        if (fx1.b.m(strH)) {
            a2 a2VarG = jx1.c.d().g();
            if (a2VarG != null) {
                strH = fx1.b.h(a2VarG.f394365g);
                m2.j("HABBYGE-MALI.HellSessionMonitor", "getLastPageName, lastPageName-2: %s", strH);
                if (TextUtils.isEmpty(strH)) {
                    strH = fx1.b.h(a2VarG.f394366h);
                    m2.j("HABBYGE-MALI.HellSessionMonitor", "activityIn, lastPageName-3: %s", strH);
                }
            }
        } else {
            strH = fx1.b.h(strH);
        }
        m2.j("HABBYGE-MALI.HellSessionMonitor", "getLastPageName, lastPageName: %s", strH);
        return TextUtils.isEmpty(strH) ? "MainUI" : strH;
    }

    public static void p(String str, long j16) {
        m2.j("HABBYGE-MALI.HellSessionMonitor", "notify session close [%s] [%d]", str, Long.valueOf(j16));
        SessionChangeEvent sessionChangeEvent = new SessionChangeEvent();
        rt rtVar = sessionChangeEvent.f52099g;
        rtVar.f214017a = str;
        rtVar.f214018b = j16;
        rtVar.f214019c = 1;
        sessionChangeEvent.e();
    }

    public static void q(String str, long j16) {
        m2.j("HABBYGE-MALI.HellSessionMonitor", "notify session start [%s] [%d]", str, Long.valueOf(j16));
        SessionChangeEvent sessionChangeEvent = new SessionChangeEvent();
        rt rtVar = sessionChangeEvent.f52099g;
        rtVar.f214017a = str;
        rtVar.f214018b = j16;
        rtVar.f214019c = 0;
        sessionChangeEvent.e();
    }

    public static void y(ks4 ks4Var) {
        int i16;
        Object[] objArr = new Object[1];
        objArr[0] = ks4Var == null ? "NULL" : ks4Var.f403407d;
        m2.j("HABBYGE-MALI.HellSessionMonitor", "HellSessionMonitor, report: %s", objArr);
        um3 um3VarI = cy1.c.i();
        if (um3VarI == null) {
            return;
        }
        rm3 rm3VarA = dy1.a.a();
        com.tencent.mm.plugin.expt.hellhound.ext.session.config.b bVar = com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.f94238a;
        LinkedList sessions = um3VarI.f411767f;
        o.f(sessions, "sessions");
        ArrayList arrayList = new ArrayList();
        for (Object obj : sessions) {
            ks4 ks4Var2 = (ks4) obj;
            String sessionId = ks4Var2.f403407d;
            o.f(sessionId, "sessionId");
            if (o.b(bVar.a(sessionId), "999") && ((i16 = ks4Var2.f403411h) == 0 || i16 == 1 || i16 == 2 || i16 == 4 || i16 == 5)) {
                arrayList.add(obj);
            }
        }
        List<ks4> listQ0 = n0.Q0(arrayList);
        m2.j("HABBYGE-MALI.HellKSessionConfig", "after, sessionList.size: " + listQ0.size(), null);
        String str = null;
        for (ks4 ks4Var3 : listQ0) {
            h65.b bVarM = bVar.m(ks4Var3.f403407d);
            if (bVarM != null) {
                str = "_" + bVarM.a(1);
            }
            m2.j("HABBYGE-MALI.HellKSessionConfig", "handleChatting, session, Start: " + ks4Var3.f403407d + ", " + str, null);
            String strD = bVar.d(ks4Var3.f403411h);
            ks4Var3.f403407d = strD;
            if (!o.b(strD, "-1")) {
                ks4Var3.f403407d += str;
            }
            m2.j("HABBYGE-MALI.HellKSessionConfig", "handleChatting, session, End: " + ks4Var3.f403407d, null);
        }
        if (!um3VarI.f411769h.isEmpty() || !sessions.isEmpty()) {
            LinkedList linkedList = rm3VarA.f409171d;
            if (!linkedList.isEmpty()) {
                m2.j("HABBYGE-MALI.HellSessionReport", "reportWhenEvent8 BEGIN !!", null);
                h.i(rm3VarA, um3VarI, false);
                h.a(um3VarI, (sm3) linkedList.getFirst());
                h.d(um3VarI, rm3VarA, ks4Var);
            }
        }
        um3 um3VarI2 = cy1.c.i();
        if (um3VarI2 != null) {
            um3VarI2.f411772n = 0L;
            cy1.c.m(um3VarI2);
        }
        dy1.b.g();
    }

    public static void z(ks4 ks4Var, String str) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        View view;
        if (ks4Var == null) {
            return;
        }
        if (ks4Var.f403407d.startsWith("142")) {
            if (str == null || fx1.b.m(str)) {
                try {
                    Fragment fragmentF = l.f(fx1.b.g(), "com.tencent.mm.ui.MoreTabUI");
                    int i16 = MoreTabUI.f185370s1;
                    Field declaredField = MoreTabUI.class.getDeclaredField("storyGallery");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(fragmentF);
                    int i17 = StoryGalleryView.f162191l1;
                    Field declaredField2 = StoryGalleryView.class.getDeclaredField("holderView");
                    declaredField2.setAccessible(true);
                    view = (View) declaredField2.get(obj);
                } catch (Exception unused) {
                    view = null;
                }
                if (view == null) {
                    m2.j("HABBYGE-MALI.FragmentMonitor", "isStoryGalleryShow = NULL", null);
                } else {
                    z = view.getVisibility() != 0;
                    m2.j("HABBYGE-MALI.FragmentMonitor", "isStoryGalleryShow: %b", Boolean.valueOf(z));
                }
                m2.j("HABBYGE-MALI.HellSessionMonitor", "retainCurSession, 142: isActive: %b", Boolean.valueOf(z));
                if (!z) {
                    return;
                }
            } else {
                m2.j("HABBYGE-MALI.HellSessionMonitor", "retainCurSession, 142: isStoryGalleryViewShow: FALSE", null);
            }
        }
        um3 um3Var = new um3();
        ks4 ks4Var2 = new ks4();
        com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.a(ks4Var);
        ks4Var2.f403407d = ks4Var.f403407d;
        m2.j("HABBYGE-MALI.HellSessionMonitor", "retainCurSession, curSession.session: %s", ks4Var.f403407d);
        ks4Var2.f403416p = true;
        ks4Var2.f403419s = 1;
        ks4Var2.f403420t = ks4Var.f403420t;
        ks4Var2.f403410g = ks4Var.f403410g;
        ks4Var2.f403411h = ks4Var.f403411h;
        ks4Var2.f403417q = ks4Var.f403417q;
        ks4Var2.f403414n = ks4Var.f403414n;
        ks4Var2.f403415o = ks4Var.f403415o;
        ks4Var2.f403408e = cy1.c.d();
        LinkedList linkedList = um3Var.f411767f;
        linkedList.addLast(ks4Var2);
        um3Var.f411768g = linkedList.size() - 1;
        m2.j("HABBYGE-MALI.HellSessionMonitor", "retainCurSession.session: %s, %s", ks4Var2.f403407d, ks4Var2.f403410g);
        cy1.c.k(um3Var);
    }

    public void a(Activity activity, int i16) {
        if (com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.c()) {
            m2.s("HABBYGE-MALI.HellSessionMonitor", "HellSessionMonitor, catchParamsOnActivityAsync: FALSE", null);
            return;
        }
        if (activity == null) {
            Map map = ey1.a.f224510a;
        } else {
            Map map2 = ey1.a.f224510a;
            if (i16 == 0) {
                int iHashCode = activity.hashCode();
                HashMap map3 = (HashMap) map2;
                if (map3.containsKey(Integer.valueOf(iHashCode))) {
                    WeakReference weakReference = (WeakReference) map3.get(Integer.valueOf(iHashCode));
                    if (weakReference == null || weakReference.get() == null) {
                        map3.remove(Integer.valueOf(iHashCode));
                        map3.put(Integer.valueOf(iHashCode), new WeakReference(activity));
                    }
                } else {
                    map3.put(Integer.valueOf(iHashCode), new WeakReference(activity));
                }
                e.a().e(400, Integer.valueOf(iHashCode));
            } else if (i16 == 2) {
                int iHashCode2 = activity.hashCode();
                HashMap map4 = (HashMap) map2;
                if (map4.containsKey(Integer.valueOf(iHashCode2))) {
                    WeakReference weakReference2 = (WeakReference) map4.get(Integer.valueOf(iHashCode2));
                    if (weakReference2 == null || weakReference2.get() == null) {
                        map4.remove(Integer.valueOf(iHashCode2));
                        map4.put(Integer.valueOf(iHashCode2), new WeakReference(activity));
                    }
                } else {
                    map4.put(Integer.valueOf(iHashCode2), new WeakReference(activity));
                }
                e.a().e(401, Integer.valueOf(iHashCode2));
            }
        }
        Map map5 = ey1.c.f224512a;
        if (activity == null) {
            return;
        }
        if (i16 == 0) {
            synchronized (ey1.c.class) {
                int iHashCode3 = activity.hashCode();
                Map map6 = ey1.c.f224512a;
                if (((HashMap) map6).containsKey(Integer.valueOf(iHashCode3))) {
                    WeakReference weakReference3 = (WeakReference) ((HashMap) map6).get(Integer.valueOf(iHashCode3));
                    if (weakReference3 == null || weakReference3.get() == null) {
                        ((HashMap) map6).remove(Integer.valueOf(iHashCode3));
                        HashMap map7 = (HashMap) map6;
                        map7.put(Integer.valueOf(iHashCode3), new WeakReference(activity));
                    }
                } else {
                    HashMap map8 = (HashMap) map6;
                    map8.put(Integer.valueOf(iHashCode3), new WeakReference(activity));
                }
                e.a().e(402, Integer.valueOf(iHashCode3));
            }
            return;
        }
        if (i16 != 2) {
            return;
        }
        synchronized (ey1.c.class) {
            int iHashCode4 = activity.hashCode();
            Map map9 = ey1.c.f224512a;
            if (((HashMap) map9).containsKey(Integer.valueOf(iHashCode4))) {
                WeakReference weakReference4 = (WeakReference) ((HashMap) map9).get(Integer.valueOf(iHashCode4));
                if (weakReference4 == null || weakReference4.get() == null) {
                    ((HashMap) map9).remove(Integer.valueOf(iHashCode4));
                    HashMap map10 = (HashMap) map9;
                    map10.put(Integer.valueOf(iHashCode4), new WeakReference(activity));
                }
            } else {
                HashMap map11 = (HashMap) map9;
                map11.put(Integer.valueOf(iHashCode4), new WeakReference(activity));
            }
            e.a().e(403, Integer.valueOf(iHashCode4));
        }
    }

    public void b(Fragment fragment, int i16) {
        ks4 ks4VarE;
        ks4 ks4VarE2;
        if (com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.c()) {
            m2.s("HABBYGE-MALI.HellSessionMonitor", "HellSessionMonitor, catchParamsOnFragment: FALSE", null);
            return;
        }
        Map map = ey1.a.f224510a;
        if (fragment != null) {
            if (i16 == 0) {
                ks4 ks4VarE3 = cy1.c.e();
                if (ks4VarE3 != null) {
                    ey1.a.d(fragment, ks4VarE3, true);
                }
            } else if (i16 == 2 && (ks4VarE2 = cy1.c.e()) != null) {
                ey1.a.d(fragment, ks4VarE2, false);
            }
        }
        Map map2 = ey1.c.f224512a;
        if (fragment == null) {
            return;
        }
        if (i16 != 0) {
            if (i16 == 2 && (ks4VarE = cy1.c.e()) != null) {
                ey1.c.a(fragment, ks4VarE, false);
                return;
            }
            return;
        }
        ks4 ks4VarE4 = cy1.c.e();
        if (ks4VarE4 != null) {
            ey1.c.a(fragment, ks4VarE4, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:495:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:605:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:719:0x0657  */
    /* JADX WARN: Type inference failed for: r0v115 */
    /* JADX WARN: Type inference failed for: r0v116, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v127 */
    /* JADX WARN: Type inference failed for: r2v64 */
    /* JADX WARN: Type inference failed for: r2v65, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v77 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(java.lang.String r32, int r33, long r34, int r36) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 2477
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ay1.c.c(java.lang.String, int, long, int):void");
    }

    public String d() {
        if (!ex1.a.d() || !ex1.a.e() || fx1.b.i() == 0) {
            return "-1";
        }
        ks4 ks4VarE = cy1.c.e();
        if (ks4VarE != null) {
            return ks4VarE.f403407d;
        }
        String str = this.f10297c;
        return str == null ? "-2" : str;
    }

    public String e() {
        ks4 ks4VarE = cy1.c.e();
        if (ks4VarE != null) {
            return com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.k(ks4VarE.f403407d) ? com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.e(ks4VarE) : com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.b(ks4VarE.f403407d);
        }
        String str = this.f10297c;
        String strB = str != null ? com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.b(str) : null;
        return TextUtils.isEmpty(strB) ? "-2" : strB;
    }

    public final String f(String str, ks4 ks4Var) {
        if (!wx1.e.d(ks4Var.f403418r) && !wx1.e.a(ks4Var.f403418r)) {
            return null;
        }
        if (!fx1.b.k(str)) {
            boolean z16 = false;
            if (!TextUtils.isEmpty(str) && (Pattern.matches("^(AppBrandUIMoveTaskToBackStubUI)[0-9]*$", str) || Pattern.matches("AppBrandUIMoveTaskToBackStubUIMM", str))) {
                z16 = true;
            }
            if (!z16) {
                return null;
            }
        }
        h65.b bVarM = com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.f94238a.m(ks4Var.f403407d);
        String str2 = com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.f94240c;
        if (bVarM == null || ym5.l.e(str2)) {
            return null;
        }
        return str2 + "_" + ((String) bVarM.a(1));
    }

    public final Pair i(ks4 ks4Var, ks4 ks4Var2, um3 um3Var) {
        int size = um3Var.f411769h.size();
        LinkedList linkedList = um3Var.f411769h;
        if (ks4Var == null && ks4Var2 == null) {
            if (size <= 0) {
                return null;
            }
            if (size < 2) {
                es4 es4Var = (es4) linkedList.getLast();
                return Pair.create(es4Var.f398481m + "_" + es4Var.f398478g, null);
            }
            if (size == 2) {
                es4 es4Var2 = (es4) linkedList.getLast();
                es4 es4Var3 = (es4) linkedList.get(0);
                return Pair.create(es4Var2.f398481m + "_" + es4Var2.f398478g, es4Var3.f398481m + "_" + es4Var3.f398478g);
            }
            es4 es4Var4 = (es4) linkedList.getLast();
            int i16 = size - 2;
            for (int i17 = i16; i17 >= 0; i17--) {
                es4 es4Var5 = (es4) linkedList.get(i17);
                if (!es4Var4.f398481m.equals(es4Var5.f398481m)) {
                    return Pair.create(es4Var4.f398481m + "_" + es4Var4.f398478g, es4Var5.f398481m + "_" + es4Var5.f398478g);
                }
            }
            es4 es4Var6 = (es4) linkedList.get(i16);
            return Pair.create(es4Var4.f398481m + "_" + es4Var4.f398478g, es4Var6.f398481m + "_" + es4Var6.f398478g);
        }
        if (ks4Var == null || ks4Var2 != null) {
            if (ks4Var == null) {
                return null;
            }
            if (size <= 0) {
                return Pair.create(ks4Var.f403407d, ks4Var2.f403407d);
            }
            if (size < 2) {
                es4 es4Var7 = (es4) linkedList.getLast();
                long j16 = es4Var7.f398478g;
                if (j16 > ks4Var.f403412i) {
                    return Pair.create(es4Var7.f398481m + "_" + es4Var7.f398478g, ks4Var.f403407d);
                }
                if (j16 <= ks4Var2.f403412i) {
                    return Pair.create(ks4Var.f403407d, ks4Var2.f403407d);
                }
                return Pair.create(ks4Var.f403407d, es4Var7.f398481m + "_" + es4Var7.f398478g);
            }
            es4 es4Var8 = (es4) linkedList.getLast();
            es4 es4Var9 = (es4) linkedList.get(size - 2);
            long j17 = es4Var8.f398478g;
            long j18 = ks4Var.f403412i;
            if (j17 <= j18) {
                if (j17 <= ks4Var2.f403412i) {
                    return Pair.create(ks4Var.f403407d, ks4Var2.f403407d);
                }
                return Pair.create(ks4Var.f403407d, es4Var8.f398481m + "_" + es4Var8.f398478g);
            }
            if (j18 >= es4Var9.f398478g) {
                return Pair.create(es4Var8.f398481m + "_" + es4Var8.f398478g, ks4Var.f403407d);
            }
            return Pair.create(es4Var8.f398481m + "_" + es4Var8.f398478g, es4Var9.f398481m + "_" + es4Var9.f398478g);
        }
        if (size <= 0) {
            return Pair.create(ks4Var.f403407d, null);
        }
        if (size < 2) {
            es4 es4Var10 = (es4) linkedList.getLast();
            if (es4Var10.f398478g > ks4Var.f403412i) {
                return Pair.create(es4Var10.f398481m + "_" + es4Var10.f398478g, ks4Var.f403407d);
            }
            return Pair.create(ks4Var.f403407d, es4Var10.f398481m + "_" + es4Var10.f398478g);
        }
        if (size == 2) {
            es4 es4Var11 = (es4) linkedList.getLast();
            es4 es4Var12 = (es4) linkedList.get(size - 2);
            long j19 = es4Var11.f398478g;
            long j26 = ks4Var.f403412i;
            if (j19 <= j26) {
                return Pair.create(ks4Var.f403407d, es4Var11.f398481m + "_" + es4Var11.f398478g);
            }
            if (es4Var12.f398478g <= j26) {
                return Pair.create(es4Var11.f398481m + "_" + es4Var11.f398478g, ks4Var.f403407d);
            }
            return Pair.create(es4Var11.f398481m + "_" + es4Var11.f398478g, es4Var12.f398481m + "_" + es4Var12.f398478g);
        }
        es4 es4Var13 = (es4) linkedList.getLast();
        if (es4Var13.f398478g <= ks4Var.f403412i) {
            return Pair.create(ks4Var.f403407d, es4Var13.f398481m + "_" + es4Var13.f398478g);
        }
        int i18 = size - 2;
        es4 es4Var14 = (es4) linkedList.get(i18);
        if (es4Var14.f398478g <= ks4Var.f403412i) {
            return Pair.create(es4Var13.f398481m + "_" + es4Var13.f398478g, ks4Var.f403407d);
        }
        if (!es4Var13.f398481m.equals(es4Var14.f398481m)) {
            return Pair.create(es4Var13.f398481m + "_" + es4Var13.f398478g, es4Var14.f398481m + "_" + es4Var14.f398478g);
        }
        while (i18 >= 0) {
            es4 es4Var15 = (es4) linkedList.get(i18);
            if (!es4Var15.f398481m.equals(es4Var13.f398481m)) {
                if (es4Var15.f398478g <= ks4Var.f403412i) {
                    return Pair.create(es4Var13.f398481m + "_" + es4Var13.f398478g, ks4Var.f403407d);
                }
                return Pair.create(es4Var13.f398481m + "_" + es4Var13.f398478g, es4Var15.f398481m + "_" + es4Var15.f398478g);
            }
            if (es4Var15.f398478g <= ks4Var.f403412i) {
                return Pair.create(es4Var13.f398481m + "_" + es4Var13.f398478g, ks4Var.f403407d);
            }
            i18--;
        }
        return Pair.create(es4Var13.f398481m + "_" + es4Var13.f398478g, ks4Var.f403407d);
    }

    public final boolean j(String str, int i16) {
        b bVar;
        if (com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.f94244g == null) {
            com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.f94244g = Boolean.valueOf(((oy1.e) ((e0) bv4.n0.c(e0.class))).Na(c0.clicfg_hell_finder_report_open_fix_session_id, false));
            m2.j("HABBYGE-MALI.HellKSessionConfig", "open fix 19943 isOpenFixSessionId = [" + com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.f94244g + ']', null);
        }
        Boolean bool = com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.f94244g;
        if (!(bool != null ? bool.booleanValue() : false) || (bVar = this.f10303i) == null) {
            return false;
        }
        m2.j("HABBYGE-MALI.HellSessionMonitor", "check FakeOn8Event last8EventPage %s, %d, cur 7eventPage %s  %d, %b", bVar.f10292b, Integer.valueOf(bVar.f10293c), str, Integer.valueOf(i16), Boolean.valueOf(this.f10303i.f10291a));
        if (this.f10303i.f10291a) {
            return (o.b("FinderChattingUI", str) || o.b("com.tencent.mm.ui.chatting.variants.FinderChattingUI", str)) && this.f10303i.f10293c != i16;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:1027:0x070c  */
    /* JADX WARN: Removed duplicated region for block: B:1050:0x079d  */
    /* JADX WARN: Removed duplicated region for block: B:1107:0x08df  */
    /* JADX WARN: Removed duplicated region for block: B:1116:0x090e  */
    /* JADX WARN: Removed duplicated region for block: B:1186:0x0a47  */
    /* JADX WARN: Removed duplicated region for block: B:1209:0x0ad6  */
    /* JADX WARN: Removed duplicated region for block: B:1288:0x0c6c  */
    /* JADX WARN: Removed duplicated region for block: B:1291:0x0c7e  */
    /* JADX WARN: Removed duplicated region for block: B:1293:0x0c82  */
    /* JADX WARN: Removed duplicated region for block: B:1297:0x0ca1  */
    /* JADX WARN: Removed duplicated region for block: B:1330:0x0d6b  */
    /* JADX WARN: Removed duplicated region for block: B:733:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:736:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:798:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:816:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:921:0x0520  */
    /* JADX WARN: Removed duplicated region for block: B:926:0x0540  */
    /* JADX WARN: Removed duplicated region for block: B:946:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:954:0x05c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k(android.app.Activity r88, wq4.a2 r89, int r90, wq4.a2 r91) {
        /*
            Method dump skipped, instructions count: 3655
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ay1.c.k(android.app.Activity, wq4.a2, int, wq4.a2):void");
    }

    public final void l(int i16, a2 a2Var, long j16) {
        boolean z16;
        m2.j("HABBYGE-MALI.HellSessionMonitor", "monitorChatUIFragment: %d", Integer.valueOf(i16));
        if (i16 != 6) {
            if (i16 == 7) {
                ks4 ks4VarE = cy1.c.e();
                if (ks4VarE == null) {
                    m2.e("HABBYGE-MALI.HellSessionMonitor", "chatUIFragmentSessionClose, curSession\u4e0d\u5408\u6cd5", null);
                    return;
                }
                h65.b bVarC = a.c();
                String str = (String) bVarC.a(0);
                int iIntValue = ((Integer) bVarC.a(1)).intValue();
                m2.j("HABBYGE-MALI.HellSessionMonitor", "chatUIFragmentSessionClose: %s, %d", str, Integer.valueOf(iIntValue));
                int i17 = ks4VarE.f403411h;
                if (iIntValue != i17) {
                    m2.e("HABBYGE-MALI.HellSessionMonitor", "chatUIFragmentSessionClose, != %d", Integer.valueOf(i17));
                    return;
                } else {
                    m2.j("HABBYGE-MALI.HellSessionMonitor", "chatUIFragmentSessionClose, ==", null);
                    t(ks4VarE, j16);
                    return;
                }
            }
            return;
        }
        FragmentActivity fragmentActivityG = fx1.b.g();
        Fragment fragmentF = fragmentActivityG == null ? null : l.f(fragmentActivityG, "com.tencent.mm.ui.chatting.ChattingUIFragment");
        int iHashCode = fragmentF == null ? 0 : fragmentF.hashCode();
        ks4 ks4VarE2 = cy1.c.e();
        if (ks4VarE2 == null) {
            String strH = a2Var != null ? fx1.b.h(a2Var.f394366h) : null;
            ks4VarE2 = o(null, strH, "ChattingUIFragment", iHashCode, j16);
            if (ks4VarE2 == null) {
                m2.e("HABBYGE-MALI.HellSessionMonitor", "chatUIFragmentSessionStart, curSession == null", null);
                return;
            } else {
                m2.j("HABBYGE-MALI.HellSessionMonitor", "chatUIFragmentSessionStart, lastPage: %s", strH);
                z16 = true;
            }
        } else {
            z16 = false;
        }
        if (z16) {
            m2.j("HABBYGE-MALI.HellSessionMonitor", "chatUIFragmentSessionStart new Session: %s", Long.valueOf(j16));
            Fragment fragmentF2 = l.f(fx1.b.g(), "com.tencent.mm.ui.chatting.ChattingUIFragment");
            dy1.b.b(ks4VarE2, "com.tencent.mm.ui.chatting.ChattingUIFragment", fragmentF2 == null ? 0 : fragmentF2.hashCode(), j16);
            ks4VarE2.f403419s = 0;
            String strB = m.b();
            if (strB == null) {
                strB = "";
            }
            ks4VarE2.f403422v = strB;
            cy1.c.a(ks4VarE2);
            v(ks4VarE2);
            return;
        }
        if (gy1.b.a(ks4VarE2.f403407d)) {
            m2.j("HABBYGE-MALI.HellSessionMonitor", "chatUIFragmentSessionStart, NOT, sessionId: %s", ks4VarE2.f403407d);
            Fragment fragmentF3 = l.f(fx1.b.g(), "com.tencent.mm.ui.chatting.ChattingUIFragment");
            dy1.b.b(ks4VarE2, "com.tencent.mm.ui.chatting.ChattingUIFragment", fragmentF3 != null ? fragmentF3.hashCode() : 0, j16);
            return;
        }
        h65.b bVarC2 = a.c();
        String str2 = (String) bVarC2.a(0);
        int iIntValue2 = ((Integer) bVarC2.a(1)).intValue();
        m2.j("HABBYGE-MALI.HellSessionMonitor", "chatUIFragmentSessionStart: %s, %d", str2, Integer.valueOf(iIntValue2));
        if (iIntValue2 == ks4VarE2.f403411h) {
            m2.j("HABBYGE-MALI.HellSessionMonitor", "chatUIFragmentSessionStart, curChatType == chatType", null);
            if (this.f10304j == 7) {
                m2.j("HABBYGE-MALI.HellSessionMonitor", "chatUIFragmentSessionStart, 7-Event", null);
                return;
            }
            m2.j("HABBYGE-MALI.HellSessionMonitor", "chatUIFragmentSessionStart, 7-Event-NOT", null);
            Fragment fragmentF4 = l.f(fx1.b.g(), "com.tencent.mm.ui.chatting.ChattingUIFragment");
            dy1.b.b(ks4VarE2, "com.tencent.mm.ui.chatting.ChattingUIFragment", fragmentF4 != null ? fragmentF4.hashCode() : 0, j16);
            return;
        }
        m2.j("HABBYGE-MALI.HellSessionMonitor", "chatUIFragmentSessionStart, curChatType!=chatType: %d, %d", Integer.valueOf(iIntValue2), Integer.valueOf(ks4VarE2.f403411h));
        t(ks4VarE2, j16);
        ks4 ks4VarO = o(null, "MainUI", "ChattingUIFragment", iHashCode, j16);
        if (ks4VarO != null) {
            Fragment fragmentF5 = l.f(fx1.b.g(), "com.tencent.mm.ui.chatting.ChattingUIFragment");
            dy1.b.b(ks4VarO, "com.tencent.mm.ui.chatting.ChattingUIFragment", fragmentF5 == null ? 0 : fragmentF5.hashCode(), j16);
            ks4VarO.f403419s = 0;
            String strB2 = m.b();
            if (strB2 == null) {
                strB2 = "";
            }
            ks4VarO.f403422v = strB2;
            cy1.c.a(ks4VarO);
            v(ks4VarO);
        }
    }

    public void m(int i16, int i17, long j16) {
        q96 q96Var;
        if (com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.c()) {
            m2.s("HABBYGE-MALI.HellSessionMonitor", "HellSessionMonitor, monitorStorySession: FALSE", null);
            return;
        }
        boolean z16 = true;
        if (i16 != 8) {
            if (i16 != 9) {
                return;
            }
            if (i17 != 1) {
                if (i17 != 3) {
                    return;
                }
                m2.j("HABBYGE-MALI.HellSessionMonitor", "monitorStoryGallery: OUT, FROM_PAUSE Event-8, !!", null);
                a2 a2VarG = jx1.c.d().g();
                if (a2VarG == null || (q96Var = a2VarG.f394362d) == null) {
                    return;
                }
                m2.j("HABBYGE-MALI.HellSessionMonitor", "monitorStoryGalleryViewSession, topActivity: %s", fx1.b.h(q96Var.f408147d));
                return;
            }
            m2.j("HABBYGE-MALI.HellSessionMonitor", "monitorStoryGallery: OUT, FROM_StoryGallery_GONE", null);
            ks4 ks4VarE = cy1.c.e();
            if (ks4VarE == null) {
                m2.e("HABBYGE-MALI.HellSessionMonitor", "closeStoryGalleryView, \u4e0d\u662f\u5408\u6cd5session !!!", null);
            } else {
                m2.j("HABBYGE-MALI.HellSessionMonitor", "closeStoryGalleryView, curSession: %s", ks4VarE.f403407d);
                if ("142".equals(com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.b(ks4VarE.f403407d))) {
                    t(ks4VarE, j16);
                } else if (!"StoryGalleryView".equals(ks4VarE.f403410g)) {
                    m2.j("HABBYGE-MALI.HellSessionMonitor", "curActivity: %s IS NOT curSession: %s startPage: %s", "StoryGalleryView", ks4VarE.f403407d, ks4VarE.f403410g);
                    cy1.c.l(ks4VarE);
                }
            }
            Fragment fragmentF = l.f(fx1.b.g(), "com.tencent.mm.ui.MoreTabUI");
            int iHashCode = fragmentF != null ? fragmentF.hashCode() : 0;
            x("com.tencent.mm.ui.MoreTabUI", iHashCode, j16);
            dy1.b.b(null, "MoreTabUI", iHashCode, j16);
            return;
        }
        if (i17 != 0) {
            if (i17 != 2) {
                return;
            }
            m2.j("HABBYGE-MALI.HellSessionMonitor", "monitorStoryGallery: IN, FROM_RESUME, Event-7, !!", null);
            return;
        }
        m2.j("HABBYGE-MALI.HellSessionMonitor", "monitorStoryGallery: IN, FROM_StoryGallery_SHOW", null);
        w("com.tencent.mm.ui.MoreTabUI", j16);
        m2.j("HABBYGE-MALI.HellSessionMonitor", "\u5173\u95ed(\u95ed\u73af)MoreTabUI\u65e0\u6548\u9875\u4e4b\u540e\uff0c\u518d\u5f00\u542f\u52a8\u6001\u89c6\u9891session", null);
        m2.j("HABBYGE-MALI.HellSessionMonitor", "openStoryGalleryView", null);
        ks4 ks4VarE2 = cy1.c.e();
        if (ks4VarE2 == null) {
            ks4VarE2 = o(null, "MoreTabUI", "StoryGalleryView", 0, j16);
            if (ks4VarE2 == null) {
                m2.e("HABBYGE-MALI.HellSessionMonitor", "openStoryGalleryView, \u4e0d\u662f\u5408\u6cd5session ~~~", null);
                return;
            }
        } else {
            m2.j("HABBYGE-MALI.HellSessionMonitor", "openStoryGalleryView, curSession: %s", ks4VarE2.f403407d);
            z16 = false;
        }
        dy1.b.b(ks4VarE2, "StoryGalleryView", 0, j16);
        if (!z16) {
            cy1.c.l(ks4VarE2);
            return;
        }
        ks4VarE2.f403419s = 0;
        String strB = m.b();
        if (strB == null) {
            strB = "";
        }
        ks4VarE2.f403422v = strB;
        cy1.c.a(ks4VarE2);
        v(ks4VarE2);
    }

    public final void n(int i16, long j16) {
        m2.j("HABBYGE-MALI.HellSessionMonitor", "newChattingUISession", null);
        ks4 ks4VarO = o(null, "MainUI", "ChattingUI", i16, j16);
        if (ks4VarO == null) {
            m2.e("HABBYGE-MALI.HellSessionMonitor", "_doChattingUIInContinue, \u4e0d\u662f\u5408\u6cd5session ~~~", null);
            return;
        }
        String strB = m.b();
        if (strB == null) {
            strB = "";
        }
        ks4VarO.f403422v = strB;
        dy1.b.b(ks4VarO, "com.tencent.mm.ui.chatting.ChattingUI", i16, j16);
        ks4VarO.f403419s = 0;
        cy1.c.a(ks4VarO);
        v(ks4VarO);
    }

    public ks4 o(Activity activity, String str, String str2, int i16, long j16) {
        String strG;
        ku3 ku3Var;
        ku3 ku3Var2;
        if (str2 == null) {
            m2.e("HABBYGE-MALI.HellSessionMonitor", "newSession: dstPageName is NULL", null);
            return null;
        }
        m2.j("HABBYGE-MALI.HellSessionMonitor", "newSession: srcPageName: %s, dstPageName: %s", str, str2);
        if ("WebViewUI".equals(str2)) {
            ku3Var = new ku3();
            ku3Var.f403456d = "minimize_secene";
            ku3Var.f403457e = lx1.b.c("minimize_secene");
            ku3Var2 = new ku3();
            ku3Var2.f403456d = "KPublisherId";
            ku3Var2.f403457e = lx1.b.c("KPublisherId");
            ArrayList arrayList = new ArrayList();
            arrayList.add(ku3Var.f403457e);
            arrayList.add(ku3Var2.f403457e);
            strG = com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.g(activity, str, str2, arrayList);
            m2.j("HABBYGE-MALI.HellSessionMonitor", "newSession(WebViewUI)sid = %s, %s", strG, Long.valueOf(j16));
        } else {
            strG = com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.g(activity, str, str2, null);
            m2.j("HABBYGE-MALI.HellSessionMonitor", "newSession(no args)sid = %s, %s", strG, Long.valueOf(j16));
            ku3Var = null;
            ku3Var2 = null;
        }
        if (TextUtils.isEmpty(strG)) {
            return null;
        }
        ks4 ks4Var = new ks4();
        ks4Var.f403407d = strG + "_" + j16;
        ks4Var.f403408e = cy1.c.d();
        ks4Var.f403410g = str2;
        ks4Var.f403421u = i16;
        ks4Var.f403415o = str;
        ks4Var.f403412i = j16;
        if ("WebViewUI".equals(str2)) {
            fs4 fs4Var = new fs4();
            ks4Var.f403414n = fs4Var;
            fs4Var.f399354d.add(ku3Var);
            ks4Var.f403414n.f399354d.add(ku3Var2);
        } else {
            String str3 = ks4Var.f403410g;
            f fVar = wx1.g.f417870h;
            if (fVar.a(str, str2)) {
                if (o.b("ConvBoxServiceConversationUI", str)) {
                    ks4Var.f403411h = 1;
                } else if (fVar.d(str)) {
                    ks4Var.f403422v = d();
                } else {
                    str3 = ks4Var.f403415o;
                }
            }
            if ("ChattingUI".equals(str3)) {
                h65.b bVarB = a.b();
                ks4Var.f403417q = (String) bVarB.a(0);
                ks4Var.f403411h = ((Integer) bVarB.a(1)).intValue();
            } else if ("ChattingUIFragment".equals(str3)) {
                h65.b bVarC = a.c();
                ks4Var.f403417q = (String) bVarC.a(0);
                ks4Var.f403411h = ((Integer) bVarC.a(1)).intValue();
            }
            com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.a(ks4Var);
            m2.j("HABBYGE-MALI.HellSessionMonitor", "newSession, %s", ks4Var.f403407d);
        }
        ks4Var.f403418r = str2;
        m2.j("HABBYGE-MALI.HellSessionMonitor", "newSession: %s, %s", ks4Var.f403407d, str2);
        this.f10297c = ks4Var.f403407d;
        return ks4Var;
    }

    public void r(int i16) {
        this.f10295a.getClass();
        m2.j("HABBYGE-MALI.FloatBallSessionHandler", "onFloatSession, %d", Integer.valueOf(i16));
        hy1.d.d(-1, i16);
        ou2 ou2VarA = hy1.d.a();
        if (ou2VarA == null) {
            ou2VarA = new ou2();
        }
        ou2VarA.f406806d = i16;
        hy1.d.b(ou2VarA);
    }

    public void s(boolean z16, String str, int i16, long j16) {
        if (z16) {
            String strH = fx1.b.h(str);
            if ("AppBrandLaunchProxyUI".equals(strH) || "AppBrandPreLoadingUI".equals(strH)) {
                return;
            }
        }
        m2.s("HABBYGE-MALI.HellSessionMonitor", "onFloatSessionExit: %b, %s", Boolean.valueOf(z16), str);
        hy1.c cVar = this.f10295a;
        cVar.getClass();
        ou2 ou2VarA = hy1.d.a();
        if (ou2VarA == null) {
            ou2VarA = new ou2();
        }
        ou2VarA.f406810h = false;
        hy1.d.b(ou2VarA);
        Pair pairC = hy1.d.c();
        if (pairC == null) {
            return;
        }
        int iIntValue = ((Integer) pairC.first).intValue();
        int iIntValue2 = ((Integer) pairC.second).intValue();
        m2.j("HABBYGE-MALI.FloatBallSessionHandler", "onFloatSessionExit, finish: %b, %d, %d", Boolean.valueOf(z16), Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        if (iIntValue == 2 && iIntValue2 != 3 && iIntValue2 != 4) {
            m2.s("HABBYGE-MALI.FloatBallSessionHandler", "FoatBall, onFloatSessionExit: onFloatMenuItemClicked", null);
            return;
        }
        ks4 ks4VarE = cy1.c.e();
        if (ks4VarE == null) {
            m2.s("HABBYGE-MALI.FloatBallSessionHandler", "onFloatSessionExit, curSession == null", null);
            return;
        }
        if (!z16) {
            cVar.a(ks4VarE, false, iIntValue, iIntValue2, j16);
            return;
        }
        String strB = com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.b(ks4VarE.f403407d);
        if (strB == null || !strB.equals("145")) {
            m2.s("HABBYGE-MALI.FloatBallSessionHandler", "onFloatSessionExit, sid: %s, %s", strB, ks4VarE.f403407d);
            return;
        }
        ou2 ou2VarA2 = hy1.d.a();
        int i17 = ou2VarA2 == null ? -1 : ou2VarA2.f406806d;
        if (i17 == 3 || i17 == 4) {
            ou2 ou2VarA3 = hy1.d.a();
            m2.j("HABBYGE-MALI.FloatBallSessionHandler", "FloatBall, state, read %d", Integer.valueOf(ou2VarA3 == null ? 8 : ou2VarA3.f406811i));
            ou2 ou2VarA4 = hy1.d.a();
            if ((ou2VarA4 == null ? 8 : ou2VarA4.f406811i) == 8) {
                cVar.a(ks4VarE, true, iIntValue, iIntValue2, j16);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x0132  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void t(wq4.ks4 r19, long r20) {
        /*
            Method dump skipped, instructions count: 689
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ay1.c.t(wq4.ks4, long):void");
    }

    public void u(ks4 ks4Var, long j16, boolean z16) {
        String str;
        if (z16 || ks4Var == null || (str = ks4Var.f403407d) == null || !str.startsWith("150")) {
            t(ks4Var, j16);
            this.f10308n = false;
        } else {
            m2.e("HABBYGE-MALI.HellSessionMonitor", "HABBYGE-MLAI, onSessionClose, curSession ge pi la !!!!!!", null);
            this.f10308n = true;
        }
    }

    public void v(ks4 ks4Var) {
        if (ks4Var == null) {
            return;
        }
        m2.j("HABBYGE-MALI.HellSessionMonitor", "onSessionStart: %s, %s, %s", ks4Var.f403407d, Long.valueOf(ks4Var.f403412i), ks4Var.f403422v);
        y.f376808l.getClass();
        if ("143".equals(com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.b(ks4Var.f403407d))) {
            ux1.i iVar = ux1.o.f376758a;
        }
        m.a(ks4Var.f403407d);
        j jVar = k.f206831a;
        int iA = kx1.a.a();
        if (iA == 7 || iA == 8) {
            m2.j("HABBYGE-MALI.SessionPairDao", "setCurSession, activityMethod: " + iA, null);
        } else {
            wo5 wo5VarA = jVar.a();
            if (wo5VarA == null) {
                wo5VarA = new wo5();
            }
            boolean z16 = wo5VarA.f413587i;
            if (z16) {
                wo5VarA.f413582d = wo5VarA.f413584f;
            } else {
                wo5VarA.f413583e = wo5VarA.f413585g;
            }
            wo5VarA.f413586h = z16;
            wo5VarA.f413587i = true;
            wo5VarA.f413584f = ks4Var;
            jVar.b(wo5VarA);
        }
        String str = ks4Var.f403407d;
        m2.j("HABBYGE-MALI.FuzzyMatch", "resetFuzzyDaoOnStart: " + str, null);
        if (str != null) {
            yx1.b bVar = yx1.c.f440229a;
            sw2 sw2VarA = bVar.a();
            if (sw2VarA != null) {
                LinkedList linkedList = sw2VarA.f410243d;
                for (int size = linkedList.size() - 1; -1 < size; size--) {
                    Object obj = linkedList.get(size);
                    o.f(obj, "get(...)");
                    po5 po5Var = (po5) obj;
                    if (!o.b(str, po5Var.f407545d)) {
                        m2.j("HABBYGE-MALI.FuzzyMatchDao", "resetOnStart, need remove: " + po5Var.f407545d, null);
                        LinkedList linkedList2 = po5Var.f407546e;
                        for (int size2 = linkedList2.size() + (-1); -1 < size2; size2--) {
                            Object obj2 = linkedList2.get(size2);
                            o.f(obj2, "get(...)");
                            if (((uw2) obj2).f412031h) {
                                m2.j("HABBYGE-MALI.FuzzyMatchDao", "resetOnStart, real remove: " + po5Var.f407545d, null);
                                linkedList2.remove(size2);
                            }
                        }
                        if (linkedList2.isEmpty()) {
                            linkedList.remove(size);
                        }
                    }
                }
                bVar.d(sw2VarA);
            }
            gx1.c.d("mmkv_fuzzy_matched_bckup", new byte[0]);
            gx1.c.d("mmkv_ssionPg_matched_bckup", new byte[0]);
        }
        q(com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.b(ks4Var.f403407d), ks4Var.f403412i);
    }

    public void w(String str, long j16) {
        es4 es4Var = null;
        boolean z16 = false;
        if (this.f10307m) {
            this.f10307m = false;
            m2.e("HABBYGE-MALI.HellSessionMonitor", "onUnknownSessionClose exception !!!!!!", null);
            return;
        }
        um3 um3VarI = cy1.c.i();
        if (um3VarI != null) {
            int i16 = um3VarI.f411770i;
            LinkedList linkedList = um3VarI.f411769h;
            if (i16 >= 0 && i16 < linkedList.size()) {
                es4Var = (es4) linkedList.get(um3VarI.f411770i);
            }
        }
        if (es4Var == null) {
            return;
        }
        es4Var.f398479h = j16;
        m2.j("HABBYGE-MALI.HellSessionMonitor", "onSessionClose, unknow: %s, %s, %s, %s", str, es4Var.f398481m, Long.valueOf(es4Var.f398478g), Long.valueOf(es4Var.f398479h));
        um3 um3VarI2 = cy1.c.i();
        if (um3VarI2 != null) {
            int i17 = um3VarI2.f411770i;
            LinkedList linkedList2 = um3VarI2.f411769h;
            if (i17 >= 0 && i17 < linkedList2.size()) {
                z16 = true;
            }
            if (z16) {
                linkedList2.set(um3VarI2.f411770i, es4Var);
                cy1.c.m(um3VarI2);
            }
        }
        p(com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.h(es4Var.f398481m), j16);
    }

    public void x(String str, int i16, long j16) {
        Fragment fragmentA;
        if (TextUtils.isEmpty(str) || this.f10308n) {
            this.f10308n = false;
            this.f10307m = true;
            m2.e("HABBYGE-MALI.HellSessionMonitor", "addUnknownPage: page is NULL", null);
            return;
        }
        es4 es4Var = new es4();
        es4Var.f398481m = fx1.b.h(str);
        es4Var.f398482n = i16;
        if (this.f10305k == 7) {
            es4Var.f398478g = this.f10306l;
            this.f10305k = -1;
        } else {
            es4Var.f398478g = j16;
        }
        es4Var.f398477f = cy1.c.d();
        if ("LauncherUI".equals(es4Var.f398481m)) {
            Fragment fragmentE = l.e("com.tencent.mm.ui.LauncherUI");
            if (fragmentE != null) {
                es4Var.f398481m = fragmentE.getClass().getSimpleName();
                es4Var.f398482n = fragmentE.hashCode();
            }
        } else if (("FinderHomeUI".equals(es4Var.f398481m) || "FinderHomeAffinityUI".equals(es4Var.f398481m) || "FinderConversationUI".equals(es4Var.f398481m)) && (fragmentA = y.a()) != null) {
            es4Var.f398481m = fragmentA.getClass().getSimpleName();
        }
        String strB = m.b();
        if (strB == null) {
            strB = "";
        }
        es4Var.f398485q = strB;
        m2.j("HABBYGE-MALI.HellSessionMonitor", "onSessionStart, unknow: %s, %s, %s", es4Var.f398481m, Long.valueOf(es4Var.f398478g), es4Var.f398485q);
        um3 um3VarI = cy1.c.i();
        if (um3VarI == null) {
            um3VarI = new um3();
        }
        um3VarI.f411769h.addLast(es4Var);
        um3VarI.f411770i = um3VarI.f411769h.size() - 1;
        um3VarI.f411773o = false;
        cy1.c.m(um3VarI);
        m.a(es4Var.f398481m + "_" + es4Var.f398478g);
        j jVar = k.f206831a;
        wo5 wo5VarA = jVar.a();
        if (wo5VarA == null) {
            wo5VarA = new wo5();
        }
        boolean z16 = wo5VarA.f413587i;
        if (z16) {
            wo5VarA.f413582d = wo5VarA.f413584f;
        } else {
            wo5VarA.f413583e = wo5VarA.f413585g;
        }
        wo5VarA.f413586h = z16;
        wo5VarA.f413587i = false;
        wo5VarA.f413585g = es4Var;
        jVar.b(wo5VarA);
        q(com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.h(es4Var.f398481m), j16);
    }
}
