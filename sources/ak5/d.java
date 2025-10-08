package ak5;

import di5.l;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class d extends tk5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h0 f4102a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f4103b;

    public d(h0 h0Var, l lVar) {
        this.f4102a = h0Var;
        this.f4103b = lVar;
    }

    @Override // tk5.e
    public Object a() {
        return (ti5.d) this.f4102a.f292782d;
    }

    @Override // tk5.e
    public boolean b(Object obj) {
        ti5.d current = (ti5.d) obj;
        o.g(current, "current");
        return this.f4102a.f292782d == null;
    }

    @Override // tk5.c, tk5.e
    public void c(Object obj) {
        ti5.d current = (ti5.d) obj;
        o.g(current, "current");
        h0 h0Var = this.f4102a;
        if (h0Var.f292782d == null && ((Boolean) this.f4103b.invoke(current)).booleanValue()) {
            h0Var.f292782d = current;
        }
    }
}
