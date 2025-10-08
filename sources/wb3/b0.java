package wb3;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.kc;
import rd5.t0;
import wq4.g10;
import wq4.rq0;
import wq4.vj4;
import wq4.wj4;

@cv4.b
/* loaded from: classes7.dex */
public final class b0 extends bv4.w implements f60.w {

    /* renamed from: d, reason: collision with root package name */
    public wj4 f390334d;

    public static final long aa(b0 b0Var, wj4 wj4Var, String str, String str2) {
        Object obj;
        Object next;
        b0Var.getClass();
        LinkedList list = wj4Var.getList(7);
        kotlin.jvm.internal.o.f(list, "getActionList(...)");
        Iterator it = list.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((vj4) next).getString(0), str)) {
                break;
            }
        }
        vj4 vj4Var = (vj4) next;
        LinkedList list2 = wj4Var.getList(7);
        kotlin.jvm.internal.o.f(list2, "getActionList(...)");
        Iterator it5 = list2.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next2 = it5.next();
            if (kotlin.jvm.internal.o.b(((vj4) next2).getString(0), str2)) {
                obj = next2;
                break;
            }
        }
        vj4 vj4Var2 = (vj4) obj;
        if (vj4Var == null || vj4Var2 == null) {
            return 0L;
        }
        long j16 = vj4Var2.getLong(2) - vj4Var.getLong(2);
        if (j16 > 0) {
            return j16;
        }
        return 0L;
    }

    public void da(String action) {
        kotlin.jvm.internal.o.g(action, "action");
        long jC = kc.c();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        wj4 wj4Var = this.f390334d;
        if (wj4Var != null) {
            String string = wj4Var.getString(0);
            f60.a0 a0Var = f60.a0.f226061a;
            m2.k();
            if (!kotlin.jvm.internal.o.b(string, f60.a0.f226062b)) {
                wj4Var = null;
            }
            wj4 wj4Var2 = wj4Var;
            if (wj4Var2 != null) {
                ((t0) t0.f344539d).h(new z(action, jC, jElapsedRealtime, wj4Var2, this), "NewLifeReportAction");
            }
        }
    }

    public rq0 fa(int i16, int i17) {
        rq0 rq0VarA = i4.f235504a.a(i17);
        rq0VarA.set(1, Integer.valueOf(i16));
        rq0VarA.set(4, new g10());
        g10 g10Var = (g10) rq0VarA.getCustom(4);
        if (g10Var != null) {
            String debugInfo = "genNewLifeFinderBaseRequest[" + i16 + '-' + i17 + ']';
            f60.a0 a0Var = f60.a0.f226061a;
            kotlin.jvm.internal.o.g(debugInfo, "debugInfo");
            m2.k();
            g10Var.set(0, f60.a0.f226062b);
        }
        return rq0VarA;
    }
}
