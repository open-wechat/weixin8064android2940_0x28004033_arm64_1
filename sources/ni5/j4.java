package ni5;

import java.io.IOException;
import java.util.List;

/* loaded from: classes14.dex */
public final class j4 {

    /* renamed from: a */
    public static final j4 f311690a = new j4();

    /* renamed from: b */
    public static final vj5.s f311691b = vj5.s.f383640a;

    public final void a(StringBuilder sb6, ti5.b bVar) {
        ti5.r1 r1VarG = o4.g(bVar);
        ti5.r1 r1VarA0 = bVar.a0();
        if (r1VarG != null) {
            kk5.o0 type = ((wi5.g) r1VarG).getType();
            kotlin.jvm.internal.o.f(type, "getType(...)");
            sb6.append(d(type));
            sb6.append(".");
        }
        boolean z16 = (r1VarG == null || r1VarA0 == null) ? false : true;
        if (z16) {
            sb6.append("(");
        }
        if (r1VarA0 != null) {
            kk5.o0 type2 = ((wi5.g) r1VarA0).getType();
            kotlin.jvm.internal.o.f(type2, "getType(...)");
            sb6.append(d(type2));
            sb6.append(".");
        }
        if (z16) {
            sb6.append(")");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String b(ti5.n0 descriptor) throws IOException {
        kotlin.jvm.internal.o.g(descriptor, "descriptor");
        StringBuilder sb6 = new StringBuilder();
        sb6.append("fun ");
        j4 j4Var = f311690a;
        j4Var.a(sb6, descriptor);
        vj5.s sVar = f311691b;
        sj5.g name = ((wi5.v) descriptor).getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        sb6.append(sVar.u(name, true));
        List listV = descriptor.V();
        kotlin.jvm.internal.o.f(listV, "getValueParameters(...)");
        ph5.n0.d0(listV, sb6, ", ", "(", ")", 0, null, h4.f311676d, 48, null);
        sb6.append(": ");
        kk5.o0 returnType = descriptor.getReturnType();
        kotlin.jvm.internal.o.d(returnType);
        sb6.append(j4Var.d(returnType));
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final String c(ti5.o1 descriptor) {
        kotlin.jvm.internal.o.g(descriptor, "descriptor");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(descriptor.x() ? "var " : "val ");
        j4 j4Var = f311690a;
        j4Var.a(sb6, descriptor);
        vj5.s sVar = f311691b;
        sj5.g name = descriptor.getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        sb6.append(sVar.u(name, true));
        sb6.append(": ");
        kk5.o0 type = descriptor.getType();
        kotlin.jvm.internal.o.f(type, "getType(...)");
        sb6.append(j4Var.d(type));
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final String d(kk5.o0 type) {
        kotlin.jvm.internal.o.g(type, "type");
        return f311691b.v(type);
    }
}
