package hi2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.q2;
import sf2.j5;

/* loaded from: classes2.dex */
public class p1 {

    /* renamed from: a, reason: collision with root package name */
    public final a1 f261870a;

    /* renamed from: b, reason: collision with root package name */
    public final h2 f261871b;

    /* renamed from: c, reason: collision with root package name */
    public final kotlinx.coroutines.flow.j f261872c;

    /* renamed from: d, reason: collision with root package name */
    public List f261873d;

    /* renamed from: e, reason: collision with root package name */
    public final q1 f261874e;

    public p1(a1 loader) {
        kotlin.jvm.internal.o.g(loader, "loader");
        this.f261870a = loader;
        h2 h2VarB = q2.b(0, 0, null, 7, null);
        this.f261871b = h2VarB;
        this.f261872c = h2VarB;
        this.f261873d = new ArrayList();
        this.f261874e = new q1();
        kotlinx.coroutines.l.d(loader.getLifecycleScope(), null, null, new h1(this, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0270 A[LOOP:4: B:98:0x026a->B:100:0x0270, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x025a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(hi2.p1 r18, hi2.x r19) {
        /*
            Method dump skipped, instructions count: 989
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hi2.p1.a(hi2.p1, hi2.x):void");
    }

    public static androidx.recyclerview.widget.c0 c(p1 p1Var, List list, List list2, Map map, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDiffResult");
        }
        if ((i16 & 4) != 0) {
            map = null;
        }
        p1Var.getClass();
        return androidx.recyclerview.widget.h0.a(new l1(list, list2, p1Var, map), true);
    }

    public static void d(p1 p1Var, boolean z16, boolean z17, boolean z18, int i16, j5 j5Var, int i17, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleSnapShot");
        }
        if ((i18 & 1) != 0) {
            z16 = false;
        }
        if ((i18 & 2) != 0) {
            z17 = false;
        }
        if ((i18 & 4) != 0) {
            z18 = false;
        }
        if ((i18 & 8) != 0) {
            i16 = -1;
        }
        if ((i18 & 16) != 0) {
            j5Var = null;
        }
        if ((i18 & 32) != 0) {
            i17 = 2;
        }
        p1Var.getClass();
        if (z16 && i16 != -1 && j5Var != null) {
            p1Var.f261873d.set(i16, new i1(p1Var, j5Var, i17));
        }
        if (z17 && i16 != -1) {
            p1Var.f261873d.remove(i16);
        }
        if (!z18 || i16 == -1 || j5Var == null) {
            return;
        }
        p1Var.f261873d.add(i16, new i1(p1Var, j5Var, i17));
    }

    public final void b(androidx.recyclerview.widget.c0 c0Var, int i16) {
        this.f261873d.size();
        d05.e.launchUI$default(this.f261870a, null, null, new k1(c0Var, this, i16, null), 3, null);
    }

    public final void e(v1 v1Var, List list, e1 e1Var) {
        boolean zIsEmpty = list.isEmpty();
        List list2 = e1Var.f261793a;
        e1Var.b(list);
        if (!list2.isEmpty()) {
            if (zIsEmpty || e1Var.f261794b) {
                d05.e.launchUI$default(this.f261870a, null, null, new m1(this, null), 3, null);
            } else {
                b(c(this, this.f261873d, list, null, 4, null), e1Var.f261793a.size());
            }
            m2.j("Finder.DataMerger", "handleState: " + this.f261873d.size() + " size:" + list.size(), null);
            int iC = e1Var.c();
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new i1(this, (j5) it.next(), iC));
            }
            this.f261873d = arrayList;
        }
        m2.j("Finder.DataMerger", "sendState: " + v1Var, null);
        kotlinx.coroutines.l.d(this.f261870a.getLifecycleScope(), null, null, new o1(this, v1Var, null), 3, null);
    }
}
