package lj5;

import java.util.Map;
import ti5.x1;
import ti5.z1;

/* loaded from: classes14.dex */
public final class r0 implements x1 {

    /* renamed from: b, reason: collision with root package name */
    public final gj5.i0 f298471b;

    public r0(gj5.i0 packageFragment) {
        kotlin.jvm.internal.o.g(packageFragment, "packageFragment");
        this.f298471b = packageFragment;
    }

    @Override // ti5.x1
    public z1 b() {
        return z1.f364937a;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        gj5.i0 i0Var = this.f298471b;
        sb6.append(i0Var);
        sb6.append(": ");
        sb6.append(((Map) jk5.b0.a(i0Var.f247630o, i0Var, gj5.i0.f247627s[0])).keySet());
        return sb6.toString();
    }
}
