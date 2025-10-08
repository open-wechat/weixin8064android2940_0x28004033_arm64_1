package rg;

import java.lang.reflect.Method;
import java.util.Arrays;

/* loaded from: classes10.dex */
public final class x3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object[] f345425d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Method f345426e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y3 f345427f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(Object[] objArr, Method method, y3 y3Var) {
        super(0);
        this.f345425d = objArr;
        this.f345426e = method;
        this.f345427f = y3Var;
    }

    @Override // di5.a
    public final Object invoke() {
        y3 y3Var = this.f345427f;
        Method method = this.f345426e;
        Object[] objArr = this.f345425d;
        return objArr == null ? method.invoke(y3Var.f345437b, new Object[0]) : method.invoke(y3Var.f345437b, Arrays.copyOf(objArr, objArr.length));
    }
}
