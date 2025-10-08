package kx1;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.tencent.mm.autogen.events.OnHellMsgHappenEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.TPOptionalID;
import dl.wm;
import h65.j;
import iw1.g0;
import iw1.j0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import mx1.l;
import ux1.o;
import ux1.y;
import wq4.a2;
import wq4.an4;
import wq4.b2;
import wq4.cn4;
import wq4.j06;
import wq4.ks4;
import wq4.m76;
import wq4.q96;
import wq4.w1;

/* loaded from: classes14.dex */
public final class d {

    /* renamed from: a */
    public g0 f294459a;

    public d() {
        hx1.e.a().f265560a.f265553a = new c(this);
    }

    public static void d(d dVar, j06 j06Var) {
        String str;
        dVar.getClass();
        q96 q96Var = j06Var.f402014d;
        if (q96Var == null || TextUtils.isEmpty(q96Var.f408147d)) {
            a2 a2VarG = jx1.c.d().g();
            if (a2VarG != null) {
                str = a2VarG.f394362d.f408147d;
                lx1.d dVar2 = (lx1.d) lx1.c.a().f301258a;
                w1 w1VarA = dVar2.a();
                if (w1VarA == null) {
                    w1VarA = new w1();
                }
                w1VarA.f413056p = str;
                dVar2.b(w1VarA);
            } else {
                str = null;
            }
        } else {
            str = j06Var.f402014d.f408147d;
            lx1.c cVarA = lx1.c.a();
            boolean z16 = j06Var.f402016f;
            String canonicalName = j06Var.f402017g;
            lx1.d dVar3 = (lx1.d) cVarA.f301258a;
            w1 w1VarA2 = dVar3.a();
            if (w1VarA2 == null) {
                w1VarA2 = new w1();
            }
            if (!z16) {
                canonicalName = null;
            }
            if (canonicalName == null) {
                canonicalName = str.getClass().getCanonicalName();
            }
            w1VarA2.f413056p = canonicalName;
            dVar3.b(w1VarA2);
        }
        lx1.e.d(str, j06Var.f402017g, 100);
        String str2 = j06Var.f402015e.f408147d;
        m2.j("HABBYGE-MALI.AsyncActivityMonitor", "_startActivity, toActivity: %s, %s", str, str2);
        lx1.e.d(str2, null, 101);
        String str3 = j06Var.f402019i;
        String str4 = j06Var.f402021n;
        String str5 = j06Var.f402020m;
        if (!TextUtils.isEmpty(str3)) {
            lx1.b.b("Chat_User", str3);
        }
        if (String.valueOf(1).equals(str5) && "jd_store".equals(str4)) {
            lx1.b.b("minimize_secene", str5);
            lx1.b.b("KPublisherId", str4);
        } else {
            lx1.b.b("minimize_secene", "");
            lx1.b.b("KPublisherId", "");
        }
        o(j06Var.f402018h, str, j06Var.f402017g, str2, 0, j06Var.f402022o);
        a.f(str2);
        a.e(str);
        a.b(0);
        if (str2 == null || dVar.f294459a == null) {
            return;
        }
        gx1.c.d("hell_mmkv_fbm__", new byte[0]);
        ay1.c cVarG = ay1.c.g();
        cVarG.getClass();
        if ("VideoActivity".equals(fx1.b.h(str2))) {
            hy1.g gVar = cVarG.f10296b;
            gVar.getClass();
            m2.j("HABBYGE-MALI.VoipFloatSession", "VoipFloatSession, startMonitor", null);
            he0.a.h().l(gVar.f265615a, gVar.f265616b);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void e(kx1.d r17, wq4.q96 r18) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kx1.d.e(kx1.d, wq4.q96):void");
    }

    public static void f(d dVar, q96 q96Var) {
        dVar.getClass();
        lx1.e.d(q96Var.f408147d, null, 108);
        jx1.c.d().h(q96Var.f408147d, q96Var.f408148e, jx1.a.DESTROY);
        if (dVar.f294459a != null) {
            String str = q96Var.f408147d;
            int i16 = q96Var.f408148e;
            Map map = ey1.a.f224510a;
            HashMap map2 = (HashMap) map;
            if (!map2.isEmpty()) {
                if (i16 > 0) {
                    try {
                        ((HashMap) map).remove(Integer.valueOf(i16));
                    } catch (NumberFormatException e16) {
                        m2.n("HABBYGE-MALI.HellPageParamsCatcher", e16, "HellPageParamsCatcher, onDestroy: %s", e16.getMessage());
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = map2.entrySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry != null) {
                            Activity activity = (Activity) ((WeakReference) entry.getValue()).get();
                            if (activity != null) {
                                String canonicalName = activity.getClass().getCanonicalName();
                                if (canonicalName != null && canonicalName.equals(str)) {
                                    arrayList.add((Integer) entry.getKey());
                                    break;
                                }
                            } else {
                                arrayList.add((Integer) entry.getKey());
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        Iterator it5 = arrayList.iterator();
                        while (it5.hasNext()) {
                            map2.remove(Integer.valueOf(((Integer) it5.next()).intValue()));
                        }
                    }
                }
            }
            Map map3 = ey1.c.f224512a;
            synchronized (ey1.c.class) {
                Map map4 = ey1.c.f224512a;
                if (!((HashMap) map4).isEmpty()) {
                    if (i16 > 0) {
                        try {
                            ((HashMap) map4).remove(Integer.valueOf(i16));
                        } catch (NumberFormatException e17) {
                            m2.n("HABBYGE-MALI.HellSessionUBAParamsCatcher", e17, "HellSessionUBAParamsCatcher, onDestroy: %s", e17.getMessage());
                        }
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it6 = ((HashMap) map4).entrySet().iterator();
                        while (true) {
                            if (!it6.hasNext()) {
                                break;
                            }
                            Map.Entry entry2 = (Map.Entry) it6.next();
                            if (entry2 != null) {
                                Activity activity2 = (Activity) ((WeakReference) entry2.getValue()).get();
                                if (activity2 != null) {
                                    String canonicalName2 = activity2.getClass().getCanonicalName();
                                    if (canonicalName2 != null && canonicalName2.equals(str)) {
                                        arrayList2.add((Integer) entry2.getKey());
                                        break;
                                    }
                                } else {
                                    arrayList2.add((Integer) entry2.getKey());
                                }
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            Iterator it7 = arrayList2.iterator();
                            while (it7.hasNext()) {
                                ((HashMap) ey1.c.f224512a).remove(Integer.valueOf(((Integer) it7.next()).intValue()));
                            }
                        }
                    }
                }
            }
            ay1.c cVarG = ay1.c.g();
            cVarG.getClass();
            if ("VideoActivity".equals(fx1.b.h(str))) {
                hy1.g gVar = cVarG.f10296b;
                gVar.getClass();
                m2.j("HABBYGE-MALI.VoipFloatSession", "VoipFloatSession, stopMonitor", null);
                he0.a.h().p(gVar.f265615a, gVar.f265616b);
            }
            if ("com.tencent.mm.plugin.scanner.ui.BaseScanUI".equals(str)) {
                hx1.e.a().d(TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP);
            }
        }
    }

    public static void g(d dVar, q96 q96Var, boolean z16) {
        q96 q96Var2;
        dVar.getClass();
        q96 q96VarM = m(q96Var);
        if (q96VarM == null || TextUtils.isEmpty(q96VarM.f408147d)) {
            return;
        }
        lx1.e.d(q96VarM.f408147d, null, 103);
        jx1.f fVar = jx1.c.d().f284473a.f284474a;
        fVar.getClass();
        b2 b2VarA = jx1.b.a();
        a2 a2Var = new a2();
        q96 q96Var3 = new q96();
        a2Var.f394362d = q96Var3;
        q96Var3.f408147d = q96VarM.f408147d;
        q96Var3.f408148e = q96VarM.f408148e;
        q96Var3.f408149f = q96VarM.f408149f;
        h65.b bVarD = jx1.f.d(b2VarA, a2Var);
        if (bVarD != null) {
            m76 m76Var = (m76) bVarD.a(0);
            int iIntValue = ((Integer) bVarD.a(1)).intValue();
            if (z16 || jx1.g.a(((a2) m76Var.f404745e.getFirst()).f394362d, a2Var.f394362d)) {
                LinkedList linkedList = b2VarA.f395254d;
                if (iIntValue == linkedList.size() - 1) {
                    linkedList.remove(iIntValue);
                    linkedList.addFirst(m76Var);
                    jx1.b.b(b2VarA);
                    if (fVar.f284475a != null) {
                        ay1.c.g().k(null, a2Var, 3, fVar.c(b2VarA));
                        j0 j0Var = ex1.f.f224474d;
                        if (j0Var != null && (q96Var2 = a2Var.f394362d) != null) {
                            j0Var.B(q96Var2.f408148e);
                        }
                    }
                }
            }
        }
        dVar.p(q96VarM.f408147d, false);
        if (dVar.f294459a != null) {
            String str = q96VarM.f408147d;
            int i16 = q96VarM.f408148e;
            long j16 = q96VarM.f408149f;
            yx1.a.f440227a.c(str, j16, yx1.h.f440233e);
            nx1.c cVarC = nx1.c.c();
            cVarC.getClass();
            m2.j("HABBYGE-MALI.StoryGalleryMonitor", "_finishMMFecordUI: %s", str);
            if ("com.tencent.mm.plugin.recordvideo.activity.MMRecordUI".equals(str)) {
                cVarC.d(1, j16);
            }
            ay1.c.g().s(true, str, i16, j16);
            xx1.b.f(103, str, i16, j16);
            y.j(str);
            y.i(str);
            y.k(str);
        }
    }

    public static void h(d dVar, int i16, q96 q96Var) {
        dVar.c(i16, q96Var);
        if (dVar.f294459a != null) {
            gy1.b.b(q96Var.f408147d);
        }
    }

    public static void i(d dVar, q96 q96Var) {
        Fragment fragmentE;
        dVar.getClass();
        WeakReference weakReference = fx1.a.a().f233981c;
        Object obj = weakReference == null ? null : weakReference.get();
        Map map = ey1.a.f224510a;
        if (obj != null) {
            ey1.a.f224511b = new WeakReference(obj);
        }
        lx1.e.d(q96Var.f408147d, null, 105);
        jx1.c.d().a(q96Var.f408147d, q96Var.f408148e);
        jx1.c.d().h(q96Var.f408147d, q96Var.f408148e, jx1.a.RESUME);
        if (dVar.f294459a != null) {
            String str = q96Var.f408147d;
            int i16 = q96Var.f408148e;
            long j16 = q96Var.f408149f;
            xx1.b.f(100, str, i16, j16);
            ay1.c.g().getClass();
            if (com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.c()) {
                m2.s("HABBYGE-MALI.HellSessionMonitor", "HellSessionMonitor, monitorScanSession: FALSE", null);
            } else {
                ks4 ks4VarE = cy1.c.e();
                if (ks4VarE != null) {
                    m2.j("HABBYGE-MALI.ScanSessionHandler", "ScanSessionHandler, curSession: %s, %s", ks4VarE.f403407d, str);
                    if (gy1.b.a(ks4VarE.f403407d)) {
                        String strH = fx1.b.h(str);
                        if (fx1.b.m(str)) {
                            if (gy1.b.f257030b) {
                                gy1.b.f257030b = false;
                                ay1.c.g().t(ks4VarE, j16);
                            } else {
                                gy1.b.f257030b = true;
                                if (!TextUtils.isEmpty(strH) && gy1.b.a(ks4VarE.f403407d)) {
                                    dy1.b.c(ks4VarE, strH, i16, j16);
                                }
                            }
                        } else if (!TextUtils.isEmpty(strH) && gy1.b.a(ks4VarE.f403407d)) {
                            dy1.b.c(ks4VarE, strH, i16, j16);
                        }
                    }
                }
            }
            dy1.b.b(cy1.c.e(), str, i16, j16);
            yx1.a.f440227a.c(str, j16, yx1.h.f440232d);
            if (!fx1.b.m(str) || (fragmentE = l.e(str)) == null) {
                return;
            }
            String simpleName = fragmentE.getClass().getSimpleName();
            if ("ChattingUIFragment".equals(simpleName)) {
                return;
            }
            o.a(simpleName);
        }
    }

    public static void j(d dVar, String str, String str2) {
        dVar.getClass();
        OnHellMsgHappenEvent onHellMsgHappenEvent = new OnHellMsgHappenEvent();
        wm wmVar = onHellMsgHappenEvent.f51923g;
        wmVar.f214474a = str;
        wmVar.f214475b = str2;
        onHellMsgHappenEvent.e();
    }

    public static void k(d dVar, q96 q96Var) {
        dVar.getClass();
        lx1.e.d(q96Var.f408147d, null, 106);
        jx1.c.d().h(q96Var.f408147d, q96Var.f408148e, jx1.a.PAUSE);
        if (dVar.f294459a != null) {
            xx1.b.f(101, q96Var.f408147d, q96Var.f408148e, q96Var.f408149f);
        }
    }

    public static void l(d dVar, q96 q96Var) {
        dVar.getClass();
        if ("com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchProxyUI".equals(q96Var.f408147d)) {
            return;
        }
        lx1.e.d(q96Var.f408147d, null, 107);
        jx1.c.d().h(q96Var.f408147d, q96Var.f408148e, jx1.a.STOP);
        if (dVar.f294459a != null) {
            xx1.b.f(102, q96Var.f408147d, q96Var.f408148e, q96Var.f408149f);
        }
    }

    public static q96 m(q96 q96Var) {
        if (q96Var == null || TextUtils.isEmpty(q96Var.f408147d)) {
            try {
                h65.b bVarC = jx1.c.d().c();
                if (q96Var == null) {
                    q96Var = new q96();
                    q96Var.f408149f = System.currentTimeMillis();
                }
                q96Var.f408147d = (String) bVarC.a(0);
                q96Var.f408148e = ((Integer) bVarC.a(1)).intValue();
            } catch (Exception e16) {
                m2.n("HABBYGE-MALI.AsyncActivityMonitor", e16, "getActivityOnFinish", new Object[0]);
                return null;
            }
        }
        return q96Var;
    }

    public static h65.b n(Activity activity) {
        boolean z16;
        Fragment fragmentD = l.d(activity);
        String canonicalName = fragmentD != null ? fragmentD.getClass().getCanonicalName() : null;
        if (canonicalName == null) {
            canonicalName = activity.getClass().getCanonicalName();
            z16 = false;
        } else {
            z16 = true;
        }
        return j.c(canonicalName, Boolean.valueOf(z16));
    }

    /* JADX WARN: Removed duplicated region for block: B:261:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x01f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void o(int r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, int r10, long r11) {
        /*
            Method dump skipped, instructions count: 866
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kx1.d.o(int, java.lang.String, java.lang.String, java.lang.String, int, long):void");
    }

    public final an4 a(Intent intent, Activity activity) {
        an4 an4Var = new an4();
        if (intent != null) {
            an4Var.f394923e = intent.getFlags();
        }
        q96 q96Var = new q96();
        an4Var.f394922d = q96Var;
        if (activity == null) {
            return an4Var;
        }
        q96Var.f408147d = activity.getClass().getCanonicalName();
        an4Var.f394922d.f408148e = activity.hashCode();
        an4Var.f394922d.f408149f = System.currentTimeMillis();
        return an4Var;
    }

    public final cn4 b(Activity activity, long j16) {
        h65.c cVarD;
        cn4 cn4Var = new cn4();
        q96 q96Var = new q96();
        cn4Var.f396588d = q96Var;
        q96Var.f408147d = activity.getClass().getCanonicalName();
        cn4Var.f396588d.f408148e = activity.hashCode();
        cn4Var.f396588d.f408149f = j16;
        h65.b bVarN = n(activity);
        if (((Boolean) bVarN.a(1)).booleanValue()) {
            cVarD = j.d((String) bVarN.a(0), (Boolean) bVarN.a(1), Boolean.valueOf(fx1.b.m(activity.getClass().getCanonicalName())));
        } else {
            cVarD = j.d((String) bVarN.a(0), (Boolean) bVarN.a(1), Boolean.FALSE);
        }
        cn4Var.f396591g = (String) cVarD.a(0);
        cn4Var.f396589e = ((Boolean) cVarD.a(1)).booleanValue();
        cn4Var.f396590f = ((Boolean) cVarD.a(2)).booleanValue();
        return cn4Var;
    }

    public final void c(int i16, q96 q96Var) {
        lx1.e.d(q96Var.f408147d, null, 104);
        h65.c cVarC = lx1.e.c(101);
        String str = cVarC != null ? (String) cVarC.a(0) : null;
        if (!q96Var.f408147d.equals(str)) {
            m2.s("HABBYGE-MALI.AsyncActivityMonitor", "_onCreateEvent: %s, %s", str, q96Var.f408147d);
            o(i16, null, null, q96Var.f408147d, q96Var.f408148e, q96Var.f408149f);
        }
        jx1.c.d().h(q96Var.f408147d, q96Var.f408148e, jx1.a.CREATE);
    }

    public final void p(String str, boolean z16) {
        a.b(1);
        if (!z16 && fx1.b.m(str)) {
            m2.j("HABBYGE-MALI.AsyncActivityMonitor", "_quiteActivity come frome: moveActivityTaskToBack", null);
            return;
        }
        a2 a2VarG = jx1.c.d().g();
        String str2 = a2VarG != null ? a2VarG.f394362d.f408147d : null;
        a.c(str);
        a.d(str2);
        m2.j("HABBYGE-MALI.AsyncActivityMonitor", "setActivityActionOnFinish: from: %s, to: %s", str, str2);
    }
}
