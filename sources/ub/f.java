package ub;

import java.util.Arrays;

/* loaded from: classes11.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final q f371710a;

    /* renamed from: b, reason: collision with root package name */
    public final String f371711b;

    public f(q qVar, String str) {
        this.f371710a = qVar;
        this.f371711b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f371710a == fVar.f371710a && this.f371711b.equals(fVar.f371711b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f371710a, this.f371711b});
    }
}
