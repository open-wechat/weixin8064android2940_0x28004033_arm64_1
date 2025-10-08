package androidx.paging.compose;

import j1.p4;
import j1.r4;
import j1.u2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import ph5.h0;
import ph5.p0;
import z4.a0;
import z4.u0;
import z4.x4;
import z4.y4;
import z4.z0;

/* loaded from: classes12.dex */
public final class e {

    /* renamed from: a */
    public final kotlinx.coroutines.flow.j f7391a;

    /* renamed from: b */
    public final u2 f7392b;

    /* renamed from: c */
    public final d f7393c;

    /* renamed from: d */
    public final u2 f7394d;

    public e(kotlinx.coroutines.flow.j flow) {
        o.g(flow, "flow");
        this.f7391a = flow;
        o0 o0Var = p1.f293214a;
        f3 f3Var = b0.f293133a;
        this.f7392b = r4.c(new u0(0, 0, p0.f327427d), null, 2, null);
        this.f7393c = new d(this, new c(this), f3Var);
        z0 z0Var = j.f7403a;
        this.f7394d = r4.c(new a0(z0Var.f441847a, z0Var.f441848b, z0Var.f441849c, z0Var, null, 16, null), null, 2, null);
    }

    public static final void a(e eVar) {
        z4.f3 f3Var = eVar.f7393c.f441713a;
        int i16 = f3Var.f441496c;
        int i17 = f3Var.f441497d;
        List list = f3Var.f441494a;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            h0.u(arrayList, ((x4) it.next()).f441822b);
        }
        ((p4) eVar.f7392b).setValue(new u0(i16, i17, arrayList));
    }

    public final Object b(int i16) {
        d dVar = this.f7393c;
        dVar.f441718f = true;
        dVar.f441719g = i16;
        y4 y4Var = dVar.f441714b;
        if (y4Var != null) {
            y4Var.b(dVar.f441713a.a(i16));
        }
        z4.f3 f3Var = dVar.f441713a;
        if (i16 < 0) {
            f3Var.getClass();
        } else if (i16 < f3Var.d()) {
            int i17 = i16 - f3Var.f441496c;
            if (i17 >= 0 && i17 < f3Var.f441495b) {
                f3Var.c(i17);
            }
            return ((u0) ((p4) this.f7392b).getValue()).get(i16);
        }
        throw new IndexOutOfBoundsException("Index: " + i16 + ", Size: " + f3Var.d());
    }

    public final int c() {
        return ((u0) ((p4) this.f7392b).getValue()).d();
    }

    public final a0 d() {
        return (a0) this.f7394d.getValue();
    }
}
