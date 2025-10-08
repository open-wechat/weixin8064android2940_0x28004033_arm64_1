package oi1;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.app.z;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.o;
import oh5.f0;
import oh5.n;
import wq4.fz2;
import wq4.gz2;

/* loaded from: classes9.dex */
public final class g extends d {

    /* renamed from: b */
    public static boolean f319951b;

    /* renamed from: c */
    public static int f319952c;

    /* renamed from: a */
    public static final g f319950a = new g();

    /* renamed from: d */
    public static final Map f319953d = new LinkedHashMap();

    /* renamed from: e */
    public static final Map f319954e = new LinkedHashMap();

    /* renamed from: f */
    public static final pi1.b f319955f = new pi1.b();

    /* renamed from: g */
    public static final CopyOnWriteArrayList f319956g = new CopyOnWriteArrayList();

    /* renamed from: h */
    public static final oh5.g f319957h = oh5.h.a(f.f319949d);

    /* JADX WARN: Removed duplicated region for block: B:93:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(oi1.g r10, wq4.fz2 r11, android.content.Intent r12) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oi1.g.a(oi1.g, wq4.fz2, android.content.Intent):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(oi1.g r12, wq4.fz2 r13, android.content.Intent r14) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oi1.g.b(oi1.g, wq4.fz2, android.content.Intent):void");
    }

    public static final void c(g gVar, fz2 fz2Var, Intent intent) {
        gVar.o("on_pause", fz2Var);
        fz2 fz2VarM = gVar.m(fz2Var.f399516h);
        if (fz2VarM != null) {
            LinkedList linkedList = fz2VarM.f399521p;
            ListIterator listIterator = linkedList.listIterator(linkedList.size());
            o.f(listIterator, "listIterator(...)");
            while (listIterator.hasPrevious()) {
                gz2 gz2Var = (gz2) listIterator.previous();
                gz2Var.f400416n = fz2Var.f399519n;
                f319950a.l(fz2VarM, gz2Var, intent);
                listIterator.remove();
            }
            Iterator it = f319956g.iterator();
            while (it.hasNext()) {
                ((ni1.a) it.next()).f(fz2VarM, intent, fz2Var.f399519n);
            }
            m2.j("MicroMsg.PageLifecycleMonitor", "onActivityPause [" + fz2VarM.f399513e + "] " + fz2VarM.f399517i + ' ' + fz2Var.f399519n, null);
        }
    }

    public static final void d(g gVar, fz2 fz2Var, Intent intent) {
        gVar.o("on_resume", fz2Var);
        long j16 = fz2Var.f399519n;
        pi1.b bVar = f319955f;
        bVar.getClass();
        int i16 = bVar.f327462b;
        int i17 = fz2Var.f399517i;
        CopyOnWriteArrayList copyOnWriteArrayList = f319956g;
        if (i16 != i17) {
            m2.j("MicroMSg.ActivityStackService", bVar.f327462b + " ---> " + fz2Var.f399517i + " target activity = " + fz2Var.f399513e, null);
            fz2 fz2VarB = bVar.b();
            boolean z16 = bVar.f327463c;
            StringBuilder sb6 = new StringBuilder("stackChange ");
            sb6.append(fz2VarB != null ? fz2VarB.f399513e : null);
            sb6.append(" ---> ");
            sb6.append(fz2Var.f399513e);
            sb6.append("  ");
            sb6.append(fz2VarB != null ? Integer.valueOf(fz2VarB.f399517i) : null);
            sb6.append(" ---> ");
            sb6.append(Integer.valueOf(fz2Var.f399517i));
            sb6.append(" isCreateNewStack = ");
            sb6.append(z16);
            m2.j("MicroMsg.PageLifecycleMonitor", sb6.toString(), null);
            if (fz2VarB != null) {
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    ((ni1.a) it.next()).k(fz2VarB, fz2Var, z16, intent, j16);
                    z16 = z16;
                }
            }
            bVar.f327462b = fz2Var.f399517i;
            bVar.f327463c = false;
        }
        fz2 fz2VarM = gVar.m(fz2Var.f399516h);
        if (fz2VarM != null) {
            Iterator it5 = copyOnWriteArrayList.iterator();
            while (it5.hasNext()) {
                ((ni1.a) it5.next()).l(fz2VarM, intent, fz2Var.f399519n);
            }
            m2.j("MicroMsg.PageLifecycleMonitor", "onActivityResume [" + fz2VarM.f399513e + "] " + fz2VarM.f399517i + ' ' + fz2Var.f399519n, null);
        }
    }

    public static final void e(g gVar, fz2 fz2Var, Intent intent) {
        gVar.o("on_start", fz2Var);
        fz2 fz2VarM = gVar.m(fz2Var.f399516h);
        if (fz2VarM != null) {
            f319952c++;
            g gVar2 = f319950a;
            long j16 = fz2Var.f399519n;
            boolean z16 = f319951b;
            CopyOnWriteArrayList copyOnWriteArrayList = f319956g;
            if (!z16) {
                f319951b = true;
                fz2 fz2VarM2 = gVar2.m(fz2VarM.f399516h);
                if (fz2VarM2 != null) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((ni1.a) it.next()).b(fz2VarM2, intent, j16);
                    }
                }
                m2.j("MicroMsg.PageLifecycleMonitor", "on App In " + j16, null);
            }
            Iterator it5 = copyOnWriteArrayList.iterator();
            while (it5.hasNext()) {
                ((c) ((ni1.a) it5.next())).getClass();
            }
            m2.j("MicroMsg.PageLifecycleMonitor", "onActivityStart [" + fz2VarM.f399513e + "] " + fz2VarM.f399517i + " mActivityCount " + f319952c, null);
        }
    }

    public static final void f(g gVar, fz2 fz2Var, Intent intent) {
        gVar.o("on_stop", fz2Var);
        fz2 fz2VarM = gVar.m(fz2Var.f399516h);
        CopyOnWriteArrayList copyOnWriteArrayList = f319956g;
        if (fz2VarM != null) {
            f319952c--;
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((ni1.a) it.next()).e(fz2VarM, intent, fz2Var.f399519n);
            }
            m2.j("MicroMsg.PageLifecycleMonitor", "onActivityStop [" + fz2VarM.f399513e + "] " + fz2VarM.f399517i + " mActivityCount: " + f319952c, null);
        }
        long j16 = fz2Var.f399519n;
        if (f319952c == 0) {
            fz2 fz2Var2 = (fz2) ((LinkedHashMap) f319953d).get(Integer.valueOf(fz2Var.f399516h));
            if ((fz2Var2 == null || fz2Var2.f399520o) ? false : true) {
                f319951b = false;
                fz2 fz2VarM2 = gVar.m(fz2Var.f399516h);
                if (fz2VarM2 != null) {
                    Iterator it5 = copyOnWriteArrayList.iterator();
                    while (it5.hasNext()) {
                        ((ni1.a) it5.next()).i(fz2VarM2, intent, j16);
                    }
                }
                m2.j("MicroMsg.PageLifecycleMonitor", "on App out " + j16, null);
            }
        }
    }

    public static final void g(g gVar, gz2 gz2Var, Intent intent) {
        gVar.getClass();
        gz2 gz2Var2 = (gz2) ((LinkedHashMap) f319954e).get(Integer.valueOf(gz2Var.f400412g));
        if (gz2Var2 != null) {
            fz2 fz2VarM = gVar.m(gz2Var.f400418p);
            pi1.b bVar = f319955f;
            if (fz2VarM == null) {
                fz2VarM = bVar.b();
            }
            if (fz2VarM != null) {
                Iterator it = f319956g.iterator();
                while (it.hasNext()) {
                    ((c) ((ni1.a) it.next())).getClass();
                }
                StringBuilder sb6 = new StringBuilder();
                sb6.append(fz2VarM.f399513e);
                sb6.append(" [");
                sb6.append(gz2Var2.f400410e);
                sb6.append("] ");
                sb6.append(gz2Var2.f400415m);
                sb6.append(" parentActivity = ");
                sb6.append(gz2Var2.f400411f);
                sb6.append(" topActivity ");
                fz2 fz2VarB = bVar.b();
                sb6.append(fz2VarB != null ? fz2VarB.f399512d : null);
                sb6.append(" on destroy");
                m2.j("MicroMsg.PageLifecycleMonitor", sb6.toString(), null);
                f319950a.r(gz2Var2);
            }
        }
    }

    public static final void h(g gVar, gz2 gz2Var, Intent intent) {
        LinkedList linkedList;
        gVar.getClass();
        int i16 = gz2Var.f400412g;
        Map map = f319954e;
        gz2 gz2Var2 = (gz2) ((LinkedHashMap) map).get(Integer.valueOf(i16));
        if (gz2Var2 == null) {
            map.put(Integer.valueOf(gz2Var.f400412g), gz2Var);
            m2.j("MicroMsg.PageLifecycleMonitor", "addFragmentRecord  " + gz2Var.f400410e + ' ' + gz2Var.f400412g, null);
            gz2Var2 = gz2Var;
        }
        if (gVar.p("on_resume", gz2Var)) {
            fz2 fz2VarM = gVar.m(gz2Var.f400418p);
            if (fz2VarM == null) {
                fz2VarM = f319955f.a("on_resume");
            }
            if (fz2VarM != null && (linkedList = fz2VarM.f399521p) != null) {
                if (!linkedList.contains(gz2Var2)) {
                    gz2Var2.f400419q = linkedList.size();
                    linkedList.add(gz2Var2);
                }
                gz2Var2.f400411f = fz2VarM.f399512d;
                gz2Var2.f400418p = fz2VarM.f399516h;
            }
            if (fz2VarM != null) {
                Iterator it = f319956g.iterator();
                while (it.hasNext()) {
                    ((ni1.a) it.next()).a(fz2VarM, gz2Var2, intent, gz2Var.f400416n);
                }
                m2.j("MicroMsg.PageLifecycleMonitor", fz2VarM.f399513e + " [" + gz2Var2.f400410e + "] " + gz2Var2.f400415m + " parentActivity = " + gz2Var2.f400411f + " on resume " + gz2Var.f400416n, null);
            }
        }
    }

    public final fz2 i(Activity activity, long j16) {
        int i16;
        if (activity != null) {
            try {
                Intent intent = activity.getIntent();
                if (intent != null && intent.getComponent() != null) {
                    fz2 fz2Var = new fz2();
                    fz2Var.f399512d = activity.getClass().getName();
                    fz2Var.f399513e = activity.getClass().getSimpleName();
                    fz2Var.f399517i = activity.getTaskId();
                    fz2Var.f399514f = "";
                    int flags = intent.getFlags();
                    if ((268435456 & flags) == 0) {
                        if ((536870912 & flags) != 0) {
                            i16 = 2;
                        } else if ((67108864 & flags) == 0) {
                            i16 = (flags & 524288) != 0 ? 3 : 0;
                        }
                        fz2Var.f399515g = i16;
                        fz2Var.f399516h = activity.hashCode();
                        fz2Var.f399519n = j16;
                        fz2Var.f399520o = activity.isChangingConfigurations();
                        fz2Var.f399522q = z.f51272c;
                        return fz2Var;
                    }
                    i16 = 1;
                    fz2Var.f399515g = i16;
                    fz2Var.f399516h = activity.hashCode();
                    fz2Var.f399519n = j16;
                    fz2Var.f399520o = activity.isChangingConfigurations();
                    fz2Var.f399522q = z.f51272c;
                    return fz2Var;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final gz2 j(Fragment fragment, String str, String str2, boolean z16, long j16) {
        gz2 gz2Var = new gz2();
        gz2Var.f400409d = fragment.getClass().getName();
        gz2Var.f400410e = fragment.getClass().getSimpleName();
        FragmentActivity activity = fragment.getActivity();
        gz2Var.f400411f = activity != null ? activity.getClass().getName() : null;
        FragmentActivity activity2 = fragment.getActivity();
        gz2Var.f400418p = activity2 != null ? activity2.hashCode() : 0;
        gz2Var.f400412g = fragment.hashCode();
        gz2Var.f400416n = j16;
        gz2Var.f400414i = str;
        gz2Var.f400417o = z16;
        gz2Var.f400415m = str2;
        return gz2Var;
    }

    public final void l(fz2 fz2Var, gz2 gz2Var, Intent intent) {
        if (p("on_pause", gz2Var)) {
            Iterator it = f319956g.iterator();
            while (it.hasNext()) {
                ((ni1.a) it.next()).c(fz2Var, gz2Var, intent, gz2Var.f400416n);
            }
            m2.j("MicroMsg.PageLifecycleMonitor", fz2Var.f399513e + " [" + gz2Var.f400410e + "] " + gz2Var.f400415m + " parentActivity = " + gz2Var.f400411f + " on pause " + gz2Var.f400416n, null);
        }
    }

    public final fz2 m(int i16) {
        return (fz2) ((LinkedHashMap) f319953d).get(Integer.valueOf(i16));
    }

    public final q3 n() {
        return (q3) ((n) f319957h).getValue();
    }

    public final void o(String str, fz2 fz2Var) {
        f0 f0Var;
        fz2 fz2Var2 = (fz2) ((LinkedHashMap) f319953d).get(Integer.valueOf(fz2Var.f399516h));
        if (fz2Var2 != null) {
            h hVar = h.f319958a;
            int iB = hVar.b(str);
            if (iB != fz2Var2.f399518m) {
                m2.j("MicroMsg.PageLifecycleMonitor", "moveActivityStatus " + fz2Var2.f399513e + ' ' + hVar.a(fz2Var2.f399518m) + " --> " + str, null);
                fz2Var2.f399518m = iB;
            }
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("MicroMsg.PageLifecycleMonitor", "moveActivityStatus err " + fz2Var.f399513e + ' ' + fz2Var.f399516h + " evenId " + str, null);
        }
    }

    public final boolean p(String str, gz2 gz2Var) {
        f0 f0Var;
        gz2 gz2Var2 = (gz2) ((LinkedHashMap) f319954e).get(Integer.valueOf(gz2Var.f400412g));
        if (gz2Var2 != null) {
            h hVar = h.f319958a;
            int iB = hVar.b(str);
            if (iB != gz2Var2.f400413h) {
                m2.j("MicroMsg.PageLifecycleMonitor", "moveFragmentStatus " + gz2Var2.f400410e + ' ' + hVar.a(gz2Var2.f400413h) + " --> " + str, null);
                gz2Var2.f400413h = iB;
                return true;
            }
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var != null) {
            return false;
        }
        m2.e("MicroMsg.PageLifecycleMonitor", "moveActivityStatus err " + gz2Var.f400410e + ' ' + gz2Var.f400412g + " evenId " + str, null);
        return false;
    }

    public final void q(fz2 fz2Var, long j16, Intent intent) {
        StringBuilder sb6 = new StringBuilder("outStack [");
        sb6.append(fz2Var != null ? fz2Var.f399513e : null);
        sb6.append("] ");
        sb6.append(fz2Var != null ? Integer.valueOf(fz2Var.f399517i) : null);
        m2.j("MicroMsg.PageLifecycleMonitor", sb6.toString(), null);
        if (fz2Var != null) {
            Iterator it = f319956g.iterator();
            while (it.hasNext()) {
                ((ni1.a) it.next()).h(fz2Var, intent, j16);
            }
        }
    }

    public final void r(gz2 gz2Var) {
        Map map = f319954e;
        if (!map.containsKey(Integer.valueOf(gz2Var.f400412g))) {
            m2.e("MicroMsg.PageLifecycleMonitor", "removeFragmentRecord err " + gz2Var.f400410e + ' ' + gz2Var.f400412g, null);
            return;
        }
        map.remove(Integer.valueOf(gz2Var.f400412g));
        m2.j("MicroMsg.PageLifecycleMonitor", "removeFragmentRecord  " + gz2Var.f400410e + ' ' + gz2Var.f400412g, null);
    }
}
