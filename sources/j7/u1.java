package j7;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* loaded from: classes14.dex */
public abstract class u1 extends x1 implements w1, t1 {

    /* renamed from: i */
    public List f277989i = new ArrayList();

    /* renamed from: j */
    public Set f277990j = null;

    /* renamed from: k */
    public String f277991k = null;

    /* renamed from: l */
    public Set f277992l = null;

    /* renamed from: m */
    public Set f277993m = null;

    @Override // j7.t1
    public String a() {
        return this.f277991k;
    }

    @Override // j7.t1
    public void b(Set set) {
        this.f277993m = set;
    }

    @Override // j7.t1
    public void d(Set set) {
    }

    @Override // j7.t1
    public Set e() {
        return this.f277992l;
    }

    @Override // j7.w1
    public List f() {
        return this.f277989i;
    }

    @Override // j7.t1
    public Set g() {
        return null;
    }

    @Override // j7.t1
    public void h(Set set) {
        this.f277990j = set;
    }

    public void i(a2 a2Var) {
        this.f277989i.add(a2Var);
    }

    @Override // j7.t1
    public Set j() {
        return this.f277990j;
    }

    @Override // j7.t1
    public void k(Set set) {
        this.f277992l = set;
    }

    @Override // j7.t1
    public void l(String str) {
        this.f277991k = str;
    }

    @Override // j7.t1
    public Set n() {
        return this.f277993m;
    }
}
