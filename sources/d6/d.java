package d6;

import android.database.SQLException;
import androidx.work.impl.WorkDatabase;
import c6.g0;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import t5.a0;
import t5.f0;
import t5.j0;
import t5.q0;

/* loaded from: classes11.dex */
public abstract class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final u5.c f208235d = new u5.c();

    public void a(u5.w wVar, String str) throws SQLException {
        WorkDatabase workDatabase = wVar.f369966c;
        c6.x xVarN = workDatabase.n();
        c6.b bVarI = workDatabase.i();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            g0 g0Var = (g0) xVarN;
            q0 q0VarF = g0Var.f(str2);
            if (q0VarF != q0.SUCCEEDED && q0VarF != q0.FAILED) {
                g0Var.p(q0.CANCELLED, str2);
            }
            linkedList.addAll(((c6.d) bVarI).a(str2));
        }
        u5.e eVar = wVar.f369969f;
        synchronized (eVar.f369937q) {
            a0.c().a(u5.e.f369926r, String.format("Processor cancelling %s", str), new Throwable[0]);
            ((HashSet) eVar.f369935o).add(str);
            u5.a0 a0Var = (u5.a0) ((HashMap) eVar.f369932i).remove(str);
            boolean z16 = a0Var != null;
            if (a0Var == null) {
                a0Var = (u5.a0) ((HashMap) eVar.f369933m).remove(str);
            }
            u5.e.b(str, a0Var);
            if (z16) {
                eVar.g();
            }
        }
        Iterator it = wVar.f369968e.iterator();
        while (it.hasNext()) {
            ((u5.f) it.next()).b(str);
        }
    }

    public abstract void b();

    @Override // java.lang.Runnable
    public void run() {
        u5.c cVar = this.f208235d;
        try {
            b();
            cVar.a(j0.f361492a);
        } catch (Throwable th6) {
            cVar.a(new f0(th6));
        }
    }
}
