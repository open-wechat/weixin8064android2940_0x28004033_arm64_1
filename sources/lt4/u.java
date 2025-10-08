package lt4;

import java.util.LinkedList;
import java.util.Set;
import ph5.p1;

/* loaded from: classes4.dex */
public final class u implements i {

    /* renamed from: a, reason: collision with root package name */
    public String f300514a;

    /* renamed from: b, reason: collision with root package name */
    public String[] f300515b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f300516c;

    public u(h0 cond) {
        kotlin.jvm.internal.o.g(cond, "cond");
        this.f300514a = cond.c();
        this.f300515b = cond.e();
        this.f300516c = p1.c(cond);
    }

    @Override // lt4.i
    public Set a() {
        return this.f300516c;
    }

    @Override // lt4.i
    public i b(i cond) {
        kotlin.jvm.internal.o.g(cond, "cond");
        g(cond, k.f300491e);
        return this;
    }

    @Override // lt4.n
    public String c() {
        return this.f300514a;
    }

    @Override // lt4.i
    public /* bridge */ /* synthetic */ i d(i iVar) {
        f(iVar);
        return this;
    }

    @Override // lt4.n
    public String[] e() {
        return this.f300515b;
    }

    public u f(i cond) {
        kotlin.jvm.internal.o.g(cond, "cond");
        g(cond, k.f300490d);
        return this;
    }

    public final u g(i cond, k operator) {
        String str;
        kotlin.jvm.internal.o.g(cond, "cond");
        kotlin.jvm.internal.o.g(operator, "operator");
        int iOrdinal = operator.ordinal();
        if (iOrdinal == 0) {
            str = "AND";
        } else {
            if (iOrdinal != 1) {
                throw new oh5.j();
            }
            str = "OR";
        }
        this.f300514a = "(" + this.f300514a + ") " + str + " (" + cond.c() + ')';
        LinkedList linkedList = new LinkedList();
        String[] strArr = this.f300515b;
        if (strArr != null) {
            ph5.h0.v(linkedList, strArr);
        }
        String[] strArrE = cond.e();
        if (strArrE != null) {
            ph5.h0.v(linkedList, strArrE);
        }
        this.f300515b = (String[]) linkedList.toArray(new String[0]);
        this.f300516c.addAll(cond.a());
        return this;
    }
}
