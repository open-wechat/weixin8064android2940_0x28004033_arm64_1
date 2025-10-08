package a1;

import j1.p4;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes12.dex */
public final class q0 implements n {

    /* renamed from: a */
    public final int f295a;

    /* renamed from: b */
    public final int f296b;

    /* renamed from: c */
    public final Object f297c;

    /* renamed from: d */
    public final int f298d;

    /* renamed from: e */
    public final int f299e;

    /* renamed from: f */
    public final int f300f;

    /* renamed from: g */
    public final int f301g;

    /* renamed from: h */
    public final boolean f302h;

    /* renamed from: i */
    public final List f303i;

    /* renamed from: j */
    public final q f304j;

    /* renamed from: k */
    public final long f305k;

    /* renamed from: l */
    public final boolean f306l;

    public q0(int i16, int i17, Object obj, int i18, int i19, int i26, int i27, boolean z16, List list, q qVar, long j16, kotlin.jvm.internal.i iVar) {
        this.f295a = i16;
        this.f296b = i17;
        this.f297c = obj;
        this.f298d = i18;
        this.f299e = i19;
        this.f300f = i26;
        this.f301g = i27;
        this.f302h = z16;
        this.f303i = list;
        this.f304j = qVar;
        this.f305k = j16;
        int size = list.size();
        boolean z17 = false;
        int i28 = 0;
        while (true) {
            if (i28 >= size) {
                break;
            }
            if (a(i28) != null) {
                z17 = true;
                break;
            }
            i28++;
        }
        this.f306l = z17;
    }

    public final v0.j0 a(int i16) {
        Object obj = ((p0) this.f303i.get(i16)).f282c;
        if (obj instanceof v0.j0) {
            return (v0.j0) obj;
        }
        return null;
    }

    public final int b(int i16) {
        o2.m1 m1Var = ((p0) this.f303i.get(i16)).f281b;
        return this.f302h ? m1Var.f316013e : m1Var.f316012d;
    }

    public final long c(int i16) {
        return ((p0) this.f303i.get(i16)).f280a;
    }

    public final void d(o2.l1 scope) {
        int i16;
        q0 q0Var;
        int i17;
        long jC;
        q0 q0Var2;
        q0 q0Var3 = this;
        kotlin.jvm.internal.o.g(scope, "scope");
        int size = q0Var3.f303i.size();
        int i18 = 0;
        q0 q0Var4 = q0Var3;
        while (i18 < size) {
            o2.m1 m1Var = ((p0) q0Var4.f303i.get(i18)).f281b;
            int i19 = q0Var4.f300f - (q0Var4.f302h ? m1Var.f316013e : m1Var.f316012d);
            if (q0Var4.a(i18) != null) {
                jC = q0Var4.c(i18);
                q qVar = q0Var4.f304j;
                qVar.getClass();
                Object key = q0Var4.f297c;
                kotlin.jvm.internal.o.g(key, "key");
                b bVar = (b) ((LinkedHashMap) qVar.f288c).get(key);
                if (bVar == null) {
                    i16 = size;
                    q0Var2 = q0Var4;
                    q0Var = q0Var3;
                    i17 = i18;
                } else {
                    u1 u1Var = (u1) ((ArrayList) bVar.f113b).get(i18);
                    long j16 = ((i3.m) u1Var.f324b.c()).f266507a;
                    long j17 = bVar.f112a;
                    int i26 = i18;
                    jC = i3.n.a(((int) (j16 >> 32)) + ((int) (j17 >> 32)), i3.m.b(j16) + i3.m.b(j17));
                    long j18 = u1Var.f325c;
                    long j19 = bVar.f112a;
                    i16 = size;
                    long jA = i3.n.a(((int) (j18 >> 32)) + ((int) (j19 >> 32)), i3.m.b(j18) + i3.m.b(j19));
                    if (((Boolean) ((p4) u1Var.f326d).getValue()).booleanValue()) {
                        if (qVar.b(jA) >= i19 || qVar.b(jC) >= i19) {
                            int iB = qVar.b(jA);
                            q0Var = this;
                            int i27 = q0Var.f301g;
                            if (iB > i27 && qVar.b(jC) > i27) {
                            }
                        } else {
                            q0Var = this;
                        }
                        kotlinx.coroutines.l.d(qVar.f286a, null, null, new o(u1Var, null), 3, null);
                    } else {
                        q0Var = this;
                    }
                    q0Var2 = q0Var;
                    i17 = i26;
                }
            } else {
                i16 = size;
                q0Var = q0Var3;
                i17 = i18;
                jC = q0Var4.c(i17);
                q0Var2 = q0Var4;
            }
            boolean z16 = q0Var2.f302h;
            long j26 = q0Var2.f305k;
            if (z16) {
                o2.l1.j(scope, m1Var, i3.n.a(((int) (jC >> 32)) + ((int) (j26 >> 32)), i3.m.b(jC) + i3.m.b(j26)), 0.0f, null, 6, null);
            } else {
                o2.l1.g(scope, m1Var, i3.n.a(((int) (jC >> 32)) + ((int) (j26 >> 32)), i3.m.b(jC) + i3.m.b(j26)), 0.0f, null, 6, null);
            }
            i18 = i17 + 1;
            q0Var3 = q0Var;
            q0Var4 = q0Var2;
            size = i16;
        }
    }
}
