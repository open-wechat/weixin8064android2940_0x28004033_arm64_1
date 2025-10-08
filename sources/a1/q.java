package a1;

import j1.p4;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes12.dex */
public final class q {

    /* renamed from: a */
    public final kotlinx.coroutines.x0 f286a;

    /* renamed from: b */
    public final boolean f287b;

    /* renamed from: c */
    public final Map f288c;

    /* renamed from: d */
    public Map f289d;

    /* renamed from: e */
    public int f290e;

    /* renamed from: f */
    public int f291f;

    /* renamed from: g */
    public int f292g;

    /* renamed from: h */
    public int f293h;

    /* renamed from: i */
    public final Set f294i;

    public q(kotlinx.coroutines.x0 scope, boolean z16) {
        kotlin.jvm.internal.o.g(scope, "scope");
        this.f286a = scope;
        this.f287b = z16;
        this.f288c = new LinkedHashMap();
        this.f289d = ph5.q0.f327432d;
        this.f290e = -1;
        this.f292g = -1;
        this.f294i = new LinkedHashSet();
    }

    public final int a(int i16, int i17, int i18, long j16, boolean z16, int i19, int i26) {
        boolean z17 = false;
        int i27 = this.f292g;
        boolean z18 = z16 ? i27 > i16 : i27 < i16;
        int i28 = this.f290e;
        if (z16 ? i28 < i16 : i28 > i16) {
            z17 = true;
        }
        if (z18) {
            return i19 + this.f293h + (i18 * (((i16 - this.f292g) * (z16 ? -1 : 1)) - 1)) + b(j16);
        }
        if (z17) {
            return ((this.f291f - i17) - (i18 * (((this.f290e - i16) * (z16 ? -1 : 1)) - 1))) + b(j16);
        }
        return i26;
    }

    public final int b(long j16) {
        if (this.f287b) {
            return i3.m.b(j16);
        }
        int i16 = i3.m.f266506c;
        return (int) (j16 >> 32);
    }

    public final void c(q0 q0Var, b bVar) {
        List list;
        ArrayList arrayList;
        int i16;
        while (true) {
            int size = ((ArrayList) bVar.f113b).size();
            int size2 = q0Var.f303i.size();
            list = bVar.f113b;
            if (size <= size2) {
                break;
            } else {
                ph5.h0.C(list);
            }
        }
        while (true) {
            arrayList = (ArrayList) list;
            if (arrayList.size() >= q0Var.f303i.size()) {
                break;
            }
            int size3 = arrayList.size();
            long jC = q0Var.c(size3);
            long j16 = bVar.f112a;
            arrayList.add(new u1(i3.n.a(((int) (jC >> 32)) - ((int) (j16 >> 32)), i3.m.b(jC) - i3.m.b(j16)), q0Var.b(size3), null));
        }
        int size4 = arrayList.size();
        int i17 = 0;
        while (i17 < size4) {
            u1 u1Var = (u1) arrayList.get(i17);
            long j17 = u1Var.f325c;
            long j18 = bVar.f112a;
            long jA = i3.n.a(((int) (j17 >> 32)) + ((int) (j18 >> 32)), i3.m.b(j17) + i3.m.b(j18));
            long jC2 = q0Var.c(i17);
            u1Var.f323a = q0Var.b(i17);
            v0.j0 j0VarA = q0Var.a(i17);
            if (jA == jC2) {
                i16 = i17;
            } else {
                long j19 = bVar.f112a;
                i16 = i17;
                u1Var.f325c = i3.n.a(((int) (jC2 >> 32)) - ((int) (j19 >> 32)), i3.m.b(jC2) - i3.m.b(j19));
                if (j0VarA != null) {
                    ((p4) u1Var.f326d).setValue(Boolean.TRUE);
                    kotlinx.coroutines.l.d(this.f286a, null, null, new p(u1Var, j0VarA, null), 3, null);
                }
            }
            i17 = i16 + 1;
        }
    }
}
