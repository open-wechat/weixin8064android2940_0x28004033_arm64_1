package oi5;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;

/* loaded from: classes14.dex */
public abstract class j0 implements k {

    /* renamed from: a */
    public final Member f320117a;

    /* renamed from: b */
    public final Type f320118b;

    /* renamed from: c */
    public final Class f320119c;

    /* renamed from: d */
    public final List f320120d;

    public j0(Member member, Type type, Class cls, Type[] typeArr, kotlin.jvm.internal.i iVar) {
        List listU0;
        this.f320117a = member;
        this.f320118b = type;
        this.f320119c = cls;
        if (cls != null) {
            kotlin.jvm.internal.l0 l0Var = new kotlin.jvm.internal.l0(2);
            l0Var.a(cls);
            l0Var.b(typeArr);
            listU0 = ph5.c0.i(l0Var.d(new Type[l0Var.c()]));
        } else {
            listU0 = ph5.z.u0(typeArr);
        }
        this.f320120d = listU0;
    }

    @Override // oi5.k
    public List a() {
        return this.f320120d;
    }

    @Override // oi5.k
    public final Member b() {
        return this.f320117a;
    }

    public void c(Object[] objArr) {
        j.a(this, objArr);
    }

    public final void d(Object obj) {
        if (obj == null || !this.f320117a.getDeclaringClass().isInstance(obj)) {
            throw new IllegalArgumentException("An object member requires the object instance passed as the first argument.");
        }
    }

    @Override // oi5.k
    public final Type getReturnType() {
        return this.f320118b;
    }
}
