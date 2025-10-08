package rs2;

import android.content.Context;
import java.util.Arrays;
import java.util.LinkedList;
import wq4.gk0;
import wq4.x46;

/* loaded from: classes9.dex */
public final class b1 extends js2.g {

    /* renamed from: q, reason: collision with root package name */
    public final LinkedList f348979q;

    /* renamed from: r, reason: collision with root package name */
    public int f348980r;

    /* renamed from: s, reason: collision with root package name */
    public String f348981s;

    /* renamed from: t, reason: collision with root package name */
    public String f348982t;

    /* renamed from: u, reason: collision with root package name */
    public final di5.a f348983u;

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f348984v;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f348985w;

    public b1(int i16, int i17) {
        super(i16, i17);
        this.f348979q = new LinkedList();
        this.f348980r = 3;
        this.f348981s = "";
        this.f348982t = "";
        this.f348983u = x0.f349181d;
        this.f348984v = oh5.h.a(new z0(this));
        this.f348985w = oh5.h.a(new a1(this));
    }

    @Override // js2.g
    public void a(Context context, js2.e eVar, Object... extraData) {
        kotlin.jvm.internal.o.g(extraData, "extraData");
        Arrays.copyOf(extraData, extraData.length);
        LinkedList linkedList = this.f348979q;
        if (linkedList.isEmpty()) {
            gk0 gk0Var = new gk0();
            gk0Var.f399999f = es2.p.f223688d;
            gk0Var.f399998e = 0;
            x46 x46Var = new x46();
            x46Var.f414009d = g();
            x46Var.f414010e = "LocalRelevantQuery";
            x46Var.f414013h = 1;
            gk0Var.f399997d = x46Var;
            linkedList.add(gk0Var);
        }
        t0 t0VarM = m();
        t0 t0Var = eVar instanceof t0 ? (t0) eVar : null;
        t0VarM.f349160a = t0Var != null ? t0Var.f349160a : null;
    }

    @Override // js2.g
    public js2.f i() {
        return (w0) ((oh5.n) this.f348985w).getValue();
    }

    public final t0 m() {
        return (t0) ((oh5.n) this.f348984v).getValue();
    }
}
