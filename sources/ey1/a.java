package ey1;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import lx1.d;
import lx1.e;
import mx1.f;
import wq4.js4;
import wq4.ks4;
import wq4.ro5;
import wq4.sm3;
import wq4.so5;
import wq4.vo5;
import wq4.w1;
import wq4.wv2;

/* loaded from: classes14.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f224510a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public static WeakReference f224511b = null;

    public static void a(Object obj, ro5 ro5Var, String str, ks4 ks4Var, long j16, boolean z16) {
        if (z16) {
            if (ro5Var.f409206d.equals(str)) {
                e(obj, ro5Var, ks4Var.f403407d, j16, true);
            }
        } else if (ro5Var.f409206d.equals(str)) {
            e(obj, ro5Var, ks4Var.f403407d, j16, false);
        }
    }

    public static void b(Object obj, String str, ro5 ro5Var, String str2, boolean z16) {
        h65.b bVarE = dy1.b.e(str2, str);
        if (bVarE == null) {
            return;
        }
        sm3 sm3Var = (sm3) bVarE.a(0);
        Iterator it = ro5Var.f409207e.iterator();
        while (it.hasNext()) {
            js4 js4Var = (js4) it.next();
            if (js4Var != null) {
                b.a(obj, js4Var, sm3Var, false, z16);
            }
        }
        dy1.b.i(sm3Var, ((Integer) bVarE.a(1)).intValue());
    }

    public static void c(Object obj, String str, ro5 ro5Var, ro5 ro5Var2, ks4 ks4Var, boolean z16, vo5 vo5Var) {
        String str2;
        h65.c cVarC = e.c(106);
        String str3 = null;
        if (cVarC == null) {
            w1 w1VarA = ((d) lx1.c.a().f301258a).a();
            str2 = (w1VarA == null || w1VarA.f413056p.equals("")) ? null : w1VarA.f413056p;
            m2.j("HABBYGE-MALI.HellhoundUtil", "FuzzyMatch._getPrePage by activityJumpSrc: %s", str2);
            if (str2 == null) {
                wv2 wv2VarA = f.a();
                if (wv2VarA != null) {
                    str3 = wv2VarA.f413765d;
                }
                str2 = str3;
            }
        } else {
            m2.j("HABBYGE-MALI.HellhoundUtil", "FuzzyMatch._getPrePage by key_pause: %s, %b, %s", cVarC.a(0), cVarC.a(1), cVarC.a(2));
            if (((Boolean) cVarC.a(1)).booleanValue()) {
                str2 = (String) cVarC.a(2);
                if (str2 == null) {
                    wv2 wv2VarA2 = f.a();
                    if (wv2VarA2 != null) {
                        str3 = wv2VarA2.f413765d;
                    }
                    str2 = str3;
                }
            } else {
                str2 = (String) cVarC.a(0);
                if (str2 == null) {
                    wv2 wv2VarA3 = f.a();
                    if (wv2VarA3 != null) {
                        str3 = wv2VarA3.f413765d;
                    }
                    str2 = str3;
                }
            }
        }
        if (ro5Var2.f409206d.equals(str) && ro5Var.f409206d.equals(str2)) {
            int i16 = vo5Var.f412697i;
            if (i16 == 0) {
                b(obj, str, ro5Var2, ks4Var.f403407d, z16);
            } else if (i16 == 1) {
                a(obj, ro5Var2, str, ks4Var, vo5Var.f412693e, z16);
            }
        }
    }

    public static void d(Object obj, ks4 ks4Var, boolean z16) {
        int i16;
        com.tencent.mm.plugin.expt.hellhound.ext.session.config.e.a().getClass();
        so5 so5VarA = cy1.e.a();
        if (so5VarA == null) {
            m2.e("HABBYGE-MALI.HellPageParamsCatcher", "HellPageParamsCatcher, _doCatchOnActivity, config is NULL !!", null);
            return;
        }
        String strB = com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.b(ks4Var.f403407d);
        if (com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.k(ks4Var.f403407d)) {
            strB = com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.e(ks4Var);
        }
        String str = strB;
        Iterator it = so5VarA.f410053d.iterator();
        while (it.hasNext()) {
            vo5 vo5Var = (vo5) it.next();
            if (vo5Var != null && (vo5Var.f412692d.equals(str) || "-1".equals(vo5Var.f412692d))) {
                String canonicalName = obj.getClass().getCanonicalName();
                LinkedList linkedList = vo5Var.f412694f;
                int size = linkedList.size();
                if (size == 1) {
                    ro5 ro5Var = (ro5) linkedList.get(0);
                    if (ro5Var != null) {
                        String canonicalName2 = obj.getClass().getCanonicalName();
                        int i17 = vo5Var.f412697i;
                        if (i17 == 0) {
                            if (ro5Var.f409206d.equals(canonicalName2)) {
                                b(obj, canonicalName2, ro5Var, ks4Var.f403407d, z16);
                            }
                        } else if (i17 == 1) {
                            a(obj, ro5Var, canonicalName2, ks4Var, vo5Var.f412693e, z16);
                        }
                    }
                } else {
                    int i18 = 1;
                    while (true) {
                        if (i18 < size) {
                            ro5 ro5Var2 = (ro5) linkedList.get(i18 - 1);
                            ro5 ro5Var3 = (ro5) linkedList.get(i18);
                            if (ro5Var2 == null || ro5Var3 == null) {
                                i16 = i18;
                            } else {
                                int i19 = vo5Var.f412697i;
                                if (i19 == 0) {
                                    i16 = i18;
                                    c(obj, canonicalName, ro5Var2, ro5Var3, ks4Var, z16, vo5Var);
                                } else {
                                    i16 = i18;
                                    if (i19 != 1) {
                                        continue;
                                    } else if (size == 2) {
                                        long j16 = vo5Var.f412693e;
                                        if (z16) {
                                            if (ro5Var3.f409206d.equals(canonicalName)) {
                                                e(obj, ro5Var3, ks4Var.f403407d, j16, true);
                                            } else if (ro5Var2.f409206d.equals(canonicalName)) {
                                                e(obj, ro5Var2, ks4Var.f403407d, j16, true);
                                            }
                                        } else if (ro5Var3.f409206d.equals(canonicalName)) {
                                            e(obj, ro5Var3, ks4Var.f403407d, j16, false);
                                        } else if (ro5Var2.f409206d.equals(canonicalName)) {
                                            e(obj, ro5Var2, ks4Var.f403407d, j16, false);
                                        }
                                    } else {
                                        c(obj, canonicalName, ro5Var2, ro5Var3, ks4Var, z16, vo5Var);
                                    }
                                }
                            }
                            i18 = i16 + 1;
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00b4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void e(java.lang.Object r8, wq4.ro5 r9, java.lang.String r10, long r11, boolean r13) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ey1.a.e(java.lang.Object, wq4.ro5, java.lang.String, long, boolean):void");
    }

    public static void f(int i16) {
        Activity activity;
        ks4 ks4VarE;
        WeakReference weakReference = (WeakReference) ((HashMap) f224510a).get(Integer.valueOf(i16));
        if (weakReference == null || (activity = (Activity) weakReference.get()) == null || activity.isDestroyed() || (ks4VarE = cy1.c.e()) == null) {
            return;
        }
        m2.j("HABBYGE-MALI.HellPageParamsCatcher", "catchOnActivityFinishAsync: %s", ks4VarE.f403407d);
        d(activity, ks4VarE, false);
    }

    public static void g(int i16) {
        Activity activity;
        ks4 ks4VarE;
        WeakReference weakReference = (WeakReference) ((HashMap) f224510a).get(Integer.valueOf(i16));
        if (weakReference == null || (activity = (Activity) weakReference.get()) == null || activity.isDestroyed() || (ks4VarE = cy1.c.e()) == null) {
            return;
        }
        d(activity, ks4VarE, true);
    }
}
