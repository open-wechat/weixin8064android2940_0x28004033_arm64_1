package wj5;

import kk5.c2;
import ti5.e2;

/* loaded from: classes14.dex */
public class c implements lk5.f {

    /* renamed from: a */
    public final boolean f392511a;

    /* renamed from: b */
    public final ti5.b f392512b;

    /* renamed from: c */
    public final ti5.b f392513c;

    public c(boolean z16, ti5.b bVar, ti5.b bVar2) {
        this.f392511a = z16;
        this.f392512b = bVar;
        this.f392513c = bVar2;
    }

    @Override // lk5.f
    public boolean a(c2 c16, c2 c26) {
        ti5.b a16 = this.f392512b;
        kotlin.jvm.internal.o.g(a16, "$a");
        ti5.b b16 = this.f392513c;
        kotlin.jvm.internal.o.g(b16, "$b");
        kotlin.jvm.internal.o.g(c16, "c1");
        kotlin.jvm.internal.o.g(c26, "c2");
        if (kotlin.jvm.internal.o.b(c16, c26)) {
            return true;
        }
        ti5.j jVarI = c16.i();
        ti5.j jVarI2 = c26.i();
        if (!(jVarI instanceof e2) || !(jVarI2 instanceof e2)) {
            return false;
        }
        return f.f392518a.b((e2) jVarI, (e2) jVarI2, this.f392511a, new d(a16, b16));
    }
}
