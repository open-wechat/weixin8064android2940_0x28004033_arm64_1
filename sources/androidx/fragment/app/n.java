package androidx.fragment.app;

import java.util.HashSet;

/* loaded from: classes12.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public final m3 f7082a;

    /* renamed from: b, reason: collision with root package name */
    public final c4.h f7083b;

    public n(m3 m3Var, c4.h hVar) {
        this.f7082a = m3Var;
        this.f7083b = hVar;
    }

    public void a() {
        m3 m3Var = this.f7082a;
        HashSet hashSet = m3Var.f7079e;
        if (hashSet.remove(this.f7083b) && hashSet.isEmpty()) {
            m3Var.b();
        }
    }

    public boolean b() {
        l3 l3Var;
        m3 m3Var = this.f7082a;
        l3 l3VarC = l3.c(m3Var.f7077c.mView);
        l3 l3Var2 = m3Var.f7075a;
        return l3VarC == l3Var2 || !(l3VarC == (l3Var = l3.VISIBLE) || l3Var2 == l3Var);
    }
}
