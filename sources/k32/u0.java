package k32;

import android.content.Context;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.w5;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import pp2.xa;
import rg0.j1;
import wq4.mf2;
import wq4.ms0;
import wq4.ns0;

/* loaded from: classes2.dex */
public abstract class u0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final LinkedHashMap f286062d = new LinkedHashMap();

    public static void b(u0 u0Var, String username, Object obj, xa xaVar, boolean z16, boolean z17, int i16, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: _tryDoNext");
        }
        boolean z18 = (i16 & 8) != 0 ? false : z16;
        boolean z19 = (i16 & 16) != 0 ? false : z17;
        u0Var.getClass();
        kotlin.jvm.internal.o.g(username, "username");
        synchronized (u0Var.f286062d) {
            ms0 ms0Var = new ms0();
            ms0Var.set(0, Integer.valueOf(u0Var.o()));
            ms0Var.set(1, u0Var.f(obj));
            u0Var.f286062d.put(obj, new WeakReference(xaVar));
            s1 s1VarD = j1.d();
            w5 w5Var = new w5(username, ph5.b0.c(ms0Var), z18, 0, null, null, null, 120, null);
            w5Var.f235785o = z19;
            s1VarD.g(w5Var);
        }
    }

    public static void l(u0 u0Var, xa xaVar, Object obj, ns0 ns0Var, int i16, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doCallback");
        }
        if ((i16 & 4) != 0) {
            ns0Var = new ns0();
            ns0Var.set(0, Integer.valueOf(u0Var.o()));
            ns0Var.set(1, -1);
        }
        u0Var.getClass();
        if (xaVar != null) {
            xaVar.i5(obj, ns0Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void n(u0 u0Var, androidx.lifecycle.y owner, Object obj, xa xaVar, boolean z16, boolean z17, int i16, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doRequest");
        }
        boolean z18 = (i16 & 8) != 0 ? false : z16;
        u0Var.getClass();
        kotlin.jvm.internal.o.g(owner, "owner");
        ms0 ms0Var = new ms0();
        ms0Var.set(0, Integer.valueOf(u0Var.o()));
        ms0Var.set(1, u0Var.f(obj));
        Context context = owner instanceof Context ? (Context) owner : null;
        String strF = np2.c.f(context != null ? np2.c.d(context) : null);
        ma5.g gVarJ = new a(strF, ph5.b0.c(ms0Var), z18, 0, null, 24, null).j();
        gVarJ.I(owner);
        gVarJ.K(new t0(u0Var, strF, obj, xaVar));
    }

    public static void r(u0 u0Var, Object obj, xa xaVar, boolean z16, boolean z17, Long l16, String str, int i16, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryDoNext");
        }
        boolean z18 = (i16 & 4) != 0 ? false : z16;
        boolean z19 = (i16 & 8) != 0 ? false : z17;
        Long l17 = (i16 & 16) != 0 ? null : l16;
        String str2 = (i16 & 32) != 0 ? null : str;
        synchronized (u0Var.f286062d) {
            ms0 ms0Var = new ms0();
            ms0Var.set(0, Integer.valueOf(u0Var.o()));
            ms0Var.set(1, u0Var.f(obj));
            u0Var.f286062d.put(obj, new WeakReference(xaVar));
            s1 s1VarD = j1.d();
            w5 w5Var = new w5(k12.b.f285577e.A(), ph5.b0.c(ms0Var), z18, 0, null, l17, str2, 24, null);
            w5Var.f235785o = z19;
            s1VarD.g(w5Var);
        }
    }

    public abstract com.tencent.mm.protobuf.g f(Object obj);

    public abstract int o();

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        Object obj;
        Object key;
        xa xaVar;
        m2.j(p(), "errType " + i16 + " errCode " + i17 + " errMsg " + str, null);
        if (n1Var instanceof w5) {
            w5 w5Var = (w5) n1Var;
            List listO = w5Var.O();
            com.tencent.mm.modelbase.o oVar = w5Var.f235781h;
            kotlin.jvm.internal.o.d(oVar);
            com.tencent.mm.protobuf.f fVar = oVar.f66620a.f66594a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderOplogRequest");
            LinkedList list = ((mf2) fVar).getList(2);
            kotlin.jvm.internal.o.f(list, "getCmdList(...)");
            Iterator it = list.iterator();
            int i18 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i18 = -1;
                    break;
                } else {
                    if (((ms0) it.next()).getInteger(0) == o()) {
                        break;
                    } else {
                        i18++;
                    }
                }
            }
            if (i18 < 0) {
                String strP = p();
                StringBuilder sb6 = new StringBuilder("not cares cmdId: ");
                ms0 ms0Var = (ms0) ph5.n0.X(list);
                sb6.append(ms0Var != null ? Integer.valueOf(ms0Var.getInteger(0)) : null);
                m2.j(strP, sb6.toString(), null);
                return;
            }
            m2.j(p(), "retList " + listO.size(), null);
            synchronized (this.f286062d) {
                if (!this.f286062d.isEmpty()) {
                    Iterator it5 = this.f286062d.entrySet().iterator();
                    Map.Entry entry = (Map.Entry) it5.next();
                    key = entry.getKey();
                    obj = ((WeakReference) entry.getValue()).get();
                    it5.remove();
                } else {
                    obj = null;
                    key = null;
                }
            }
            if (obj == null) {
                m2.j("NetSceneFinderOplog", "callback is null", null);
            }
            if (i16 == 0 && i17 == 0) {
                Iterator it6 = listO.iterator();
                int i19 = 0;
                while (true) {
                    if (!it6.hasNext()) {
                        i19 = -1;
                        break;
                    } else {
                        if (((ns0) it6.next()).getInteger(0) == o()) {
                            break;
                        } else {
                            i19++;
                        }
                    }
                }
                if (i19 != -1 && key != null) {
                    m2.j("NetSceneFinderOplog", "handleUpdateResult " + ((ns0) listO.get(i19)).getInteger(1), null);
                    q(w5Var.f235786p, key, (ns0) listO.get(i19));
                    xa xaVar2 = (xa) obj;
                    if (xaVar2 != null) {
                        xaVar2.i5(key, (ns0) listO.get(i19));
                    }
                }
            } else if (key != null && (xaVar = (xa) obj) != null) {
                ns0 ns0Var = new ns0();
                ns0Var.set(0, Integer.valueOf(ns0Var.getInteger(0)));
                ns0Var.set(1, -1);
                xaVar.i5(key, ns0Var);
            }
            synchronized (this.f286062d) {
                if (!this.f286062d.isEmpty()) {
                    Map.Entry entry2 = (Map.Entry) this.f286062d.entrySet().iterator().next();
                    r(this, entry2.getKey(), (xa) ((WeakReference) entry2.getValue()).get(), false, false, null, null, 60, null);
                }
            }
        }
    }

    public abstract String p();

    public abstract void q(String str, Object obj, ns0 ns0Var);
}
