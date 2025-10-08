package e61;

import java.util.Arrays;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f218961a;

    /* renamed from: b, reason: collision with root package name */
    public final Class[] f218962b;

    public c(String name, Class[] parameterTypes) {
        o.g(name, "name");
        o.g(parameterTypes, "parameterTypes");
        this.f218961a = name;
        this.f218962b = parameterTypes;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!o.b(c.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.nfc.rw.model.NFCTech.MethodSignature");
        c cVar = (c) obj;
        return o.b(this.f218961a, cVar.f218961a) && Arrays.equals(this.f218962b, cVar.f218962b);
    }

    public int hashCode() {
        return (this.f218961a.hashCode() * 31) + Arrays.hashCode(this.f218962b);
    }

    public String toString() {
        return "MethodSignature(name=" + this.f218961a + ", parameterTypes=" + Arrays.toString(this.f218962b) + ')';
    }
}
