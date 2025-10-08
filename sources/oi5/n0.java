package oi5;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;

/* loaded from: classes14.dex */
public abstract class n0 implements k {

    /* renamed from: a, reason: collision with root package name */
    public final Method f320124a;

    /* renamed from: b, reason: collision with root package name */
    public final List f320125b;

    /* renamed from: c, reason: collision with root package name */
    public final Type f320126c;

    public n0(Method method, List list, kotlin.jvm.internal.i iVar) {
        this.f320124a = method;
        this.f320125b = list;
        Class<?> returnType = method.getReturnType();
        kotlin.jvm.internal.o.f(returnType, "getReturnType(...)");
        this.f320126c = returnType;
    }

    @Override // oi5.k
    public final List a() {
        return this.f320125b;
    }

    @Override // oi5.k
    public /* bridge */ /* synthetic */ Member b() {
        return null;
    }

    @Override // oi5.k
    public final Type getReturnType() {
        return this.f320126c;
    }
}
