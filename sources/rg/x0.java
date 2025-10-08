package rg;

import java.lang.reflect.Method;
import java.util.Arrays;

/* loaded from: classes4.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Method f345420d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object[] f345421e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(Method method, Object[] objArr) {
        super(0);
        this.f345420d = method;
        this.f345421e = objArr;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("#");
        sb6.append(this.f345420d.getName());
        sb6.append(": ");
        String string = Arrays.toString(this.f345421e);
        kotlin.jvm.internal.o.f(string, "toString(...)");
        sb6.append(string);
        return sb6.toString();
    }
}
