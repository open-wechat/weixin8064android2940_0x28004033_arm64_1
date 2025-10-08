package ke0;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import rg0.j1;
import x20.j;

/* loaded from: classes13.dex */
public class a {

    /* renamed from: e */
    public static volatile a f288765e;

    /* renamed from: a */
    public final g f288766a = new g();

    /* renamed from: b */
    public final ArrayList f288767b = new ArrayList();

    /* renamed from: c */
    public boolean f288768c = false;

    /* renamed from: d */
    public final q3 f288769d = new b(this, Looper.getMainLooper());

    public static a g() {
        if (f288765e == null) {
            synchronized (a.class) {
                if (f288765e == null) {
                    f288765e = new a();
                }
            }
        }
        if (!f288765e.f288768c && j1.a()) {
            a aVar = f288765e;
            if (!aVar.f288768c) {
                aVar.f288768c = true;
                g gVar = aVar.f288766a;
                gVar.getClass();
                gVar.f288789f = j1.u().d();
            }
        }
        return f288765e;
    }

    public void a(j jVar) {
        if (this.f288768c) {
            this.f288767b.add(new WeakReference(jVar));
        } else {
            m2.s("MicroMsg.NewBadge", "addWatch NewBadge has not initialized", null);
        }
    }

    public boolean b(int i16, int i17) {
        if (this.f288768c) {
            e eVarF = this.f288766a.f(i16, i17, 2);
            return (eVarF == null || k(eVarF.f288778d) == 0) ? false : true;
        }
        m2.s("MicroMsg.NewBadge", "hasDot NewBadge has not initialized", null);
        return false;
    }

    public boolean c(y2 y2Var, int i16) {
        e eVar = null;
        if (!this.f288768c) {
            m2.s("MicroMsg.NewBadge", "hasDot NewBadge has not initialized", null);
            return false;
        }
        g gVar = this.f288766a;
        e eVarB = gVar.b(y2Var);
        if (eVarB != null && (eVarB.f288777c & 2) != 0) {
            f fVarC = gVar.c(i16);
            if (fVarC != null) {
                HashMap map = fVarC.f288783d;
                String str = (String) map.get(y2Var.name());
                if (str == null || !str.equals(eVarB.f288779e)) {
                    if (str == null) {
                        map.put(y2Var.name(), gVar.e());
                        gVar.i(fVarC);
                    }
                    eVar = eVarB;
                }
            } else {
                m2.e("MicroMsg.NewBadgeDecoder", "[carl] peek, watcher == null", null);
            }
        }
        return (eVar == null || k(eVar.f288778d) == 0) ? false : true;
    }

    public boolean d(y2 y2Var, y2 y2Var2) {
        if (this.f288768c) {
            e eVarG = this.f288766a.g(y2Var, y2Var2, 2);
            return (eVarG == null || k(eVarG.f288778d) == 0) ? false : true;
        }
        m2.s("MicroMsg.NewBadge", "hasDot NewBadge has not initialized", null);
        return false;
    }

    public boolean e(int i16, int i17) {
        if (this.f288768c) {
            e eVarF = this.f288766a.f(i16, i17, 1);
            return (eVarF == null || k(eVarF.f288778d) == 0) ? false : true;
        }
        m2.s("MicroMsg.NewBadge", "hasNew NewBadge has not initialized", null);
        return false;
    }

    public boolean f(y2 y2Var, y2 y2Var2) {
        if (this.f288768c) {
            e eVarG = this.f288766a.g(y2Var, y2Var2, 1);
            return (eVarG == null || k(eVarG.f288778d) == 0) ? false : true;
        }
        m2.s("MicroMsg.NewBadge", "hasNew NewBadge has not initialized", null);
        return false;
    }

    public void h(int i16, int i17) {
        if (!this.f288768c) {
            m2.s("MicroMsg.NewBadge", "markRead NewBadge has not initialized", null);
            return;
        }
        g gVar = this.f288766a;
        e eVarA = gVar.a(i16);
        if (eVarA != null) {
            f fVarC = gVar.c(i17);
            if (fVarC == null) {
                m2.e("MicroMsg.NewBadgeDecoder", "[carl] doWatch, watcher == null, do some fix", null);
                fVarC = new f(gVar);
                fVarC.f288780a = i17;
                gVar.f288786c.put(i17, fVarC);
            }
            fVarC.f288782c.put(i16, eVarA.f288779e);
            gVar.i(fVarC);
        }
        q3 q3Var = this.f288769d;
        q3Var.sendMessage(q3Var.obtainMessage(1, new d(this, i17, i16)));
    }

    public void i(y2 y2Var, int i16) {
        if (!this.f288768c) {
            m2.s("MicroMsg.NewBadge", "markRead NewBadge has not initialized", null);
            return;
        }
        g gVar = this.f288766a;
        e eVarB = gVar.b(y2Var);
        if (eVarB != null) {
            f fVarC = gVar.c(i16);
            if (fVarC == null) {
                m2.e("MicroMsg.NewBadgeDecoder", "[carl] doWatch, watcher == null, do some fix", null);
                fVarC = new f(gVar);
                fVarC.f288780a = i16;
                gVar.f288786c.put(i16, fVarC);
            }
            fVarC.f288783d.put(y2Var.name(), eVarB.f288779e);
            gVar.i(fVarC);
        }
        q3 q3Var = this.f288769d;
        q3Var.sendMessage(q3Var.obtainMessage(1, new d(this, i16, y2Var)));
    }

    public void j(y2 y2Var, y2 y2Var2) {
        if (!this.f288768c) {
            m2.s("MicroMsg.NewBadge", "markRead NewBadge has not initialized", null);
            return;
        }
        g gVar = this.f288766a;
        e eVarB = gVar.b(y2Var);
        if (eVarB != null) {
            f fVarD = gVar.d(y2Var2);
            if (fVarD == null) {
                m2.e("MicroMsg.NewBadgeDecoder", "[carl] doWatch, watcher == null, do some fix", null);
                fVarD = new f(gVar);
                fVarD.f288781b = y2Var2;
                gVar.f288787d.put(y2Var2, fVarD);
            }
            fVarD.f288783d.put(y2Var.name(), eVarB.f288779e);
            gVar.i(fVarD);
        }
        q3 q3Var = this.f288769d;
        q3Var.sendMessage(q3Var.obtainMessage(1, new d(this, y2Var2, y2Var)));
    }

    public final int k(String str) {
        if (x8.K0(str)) {
            return 0;
        }
        return x8.D1(str, 0);
    }

    public boolean l(int i16) {
        if (this.f288768c) {
            e eVarA = this.f288766a.a(i16);
            return (eVarA == null || k(eVarA.f288778d) == 0) ? false : true;
        }
        m2.s("MicroMsg.NewBadge", "queryHasDotSourceValue NewBadge has not initialized", null);
        return false;
    }

    public void m(j jVar) {
        ArrayList arrayList;
        ArrayList arrayList2 = null;
        if (!this.f288768c) {
            m2.s("MicroMsg.NewBadge", "removeWatch NewBadge has not initialized", null);
            return;
        }
        int i16 = 0;
        while (true) {
            arrayList = this.f288767b;
            if (i16 >= arrayList.size()) {
                break;
            }
            WeakReference weakReference = (WeakReference) arrayList.get(i16);
            if (weakReference == null || weakReference.get() == null || weakReference.get() == jVar) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(weakReference);
            }
            i16++;
        }
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.remove((WeakReference) it.next());
            }
            arrayList2.clear();
        }
    }

    public final void n(int i16, int i17, String str) {
        if (!this.f288768c) {
            m2.s("MicroMsg.NewBadge", "updateDataSource NewBadge has not initialized", null);
            return;
        }
        g gVar = this.f288766a;
        e eVarA = gVar.a(i16);
        if (eVarA == null) {
            eVarA = new e(gVar);
            eVarA.f288775a = i16;
            eVarA.f288777c = i17;
            eVarA.f288778d = "";
            eVarA.f288779e = "";
            gVar.f288784a.put(i16, eVarA);
            gVar.h(eVarA);
        }
        eVarA.f288778d = str;
        eVarA.f288777c = i17;
        eVarA.f288779e = gVar.e();
        gVar.h(eVarA);
        q3 q3Var = this.f288769d;
        q3Var.sendMessage(q3Var.obtainMessage(0, new c(this, i16, i17, str)));
    }

    public final void o(y2 y2Var, int i16, String str) {
        if (!this.f288768c) {
            m2.s("MicroMsg.NewBadge", "updateDataSource NewBadge has not initialized", null);
            return;
        }
        g gVar = this.f288766a;
        e eVarB = gVar.b(y2Var);
        if (eVarB == null) {
            eVarB = new e(gVar);
            eVarB.f288776b = y2Var;
            eVarB.f288777c = i16;
            eVarB.f288778d = "";
            eVarB.f288779e = "";
            gVar.f288785b.put(y2Var, eVarB);
            gVar.h(eVarB);
        }
        eVarB.f288778d = str;
        eVarB.f288777c = i16;
        eVarB.f288779e = gVar.e();
        gVar.h(eVarB);
        q3 q3Var = this.f288769d;
        q3Var.sendMessage(q3Var.obtainMessage(0, new c(this, y2Var, i16, str)));
    }

    public void p(int i16, boolean z16) {
        n(i16, 2, !z16 ? "0" : "1");
    }

    public void q(y2 y2Var, boolean z16) {
        o(y2Var, 2, !z16 ? "0" : "1");
    }

    public void r(int i16, boolean z16) {
        n(i16, 1, !z16 ? "0" : "1");
    }

    public void s(y2 y2Var, boolean z16) {
        o(y2Var, 1, !z16 ? "0" : "1");
    }
}
