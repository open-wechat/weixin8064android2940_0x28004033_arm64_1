package dh;

import java.util.Objects;

/* loaded from: classes11.dex */
public abstract class d0 {
    public d0(String methodName, String str) {
        kotlin.jvm.internal.o.g(methodName, "methodName");
    }

    public abstract String a();

    public abstract String b();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || (!kotlin.jvm.internal.o.b(getClass(), obj.getClass()))) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return Objects.equals(b(), d0Var.b()) && Objects.equals(a(), d0Var.a());
    }
}
