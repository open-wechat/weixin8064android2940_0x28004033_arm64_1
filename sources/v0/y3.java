package v0;

import java.util.Iterator;

/* loaded from: classes12.dex */
public final class y3 implements q3 {

    /* renamed from: a */
    public final x f377656a;

    /* renamed from: b */
    public v f377657b;

    /* renamed from: c */
    public v f377658c;

    /* renamed from: d */
    public v f377659d;

    public y3(x anims) {
        kotlin.jvm.internal.o.g(anims, "anims");
        this.f377656a = anims;
    }

    @Override // v0.q3
    public boolean a() {
        return false;
    }

    @Override // v0.q3
    public v b(v initialValue, v targetValue, v initialVelocity) {
        kotlin.jvm.internal.o.g(initialValue, "initialValue");
        kotlin.jvm.internal.o.g(targetValue, "targetValue");
        kotlin.jvm.internal.o.g(initialVelocity, "initialVelocity");
        if (this.f377659d == null) {
            this.f377659d = initialVelocity.c();
        }
        v vVar = this.f377659d;
        if (vVar == null) {
            kotlin.jvm.internal.o.o("endVelocityVector");
            throw null;
        }
        int iB = vVar.b();
        for (int i16 = 0; i16 < iB; i16++) {
            v vVar2 = this.f377659d;
            if (vVar2 == null) {
                kotlin.jvm.internal.o.o("endVelocityVector");
                throw null;
            }
            vVar2.e(i16, this.f377656a.get(i16).d(initialValue.a(i16), targetValue.a(i16), initialVelocity.a(i16)));
        }
        v vVar3 = this.f377659d;
        if (vVar3 != null) {
            return vVar3;
        }
        kotlin.jvm.internal.o.o("endVelocityVector");
        throw null;
    }

    @Override // v0.q3
    public v e(long j16, v initialValue, v targetValue, v initialVelocity) {
        kotlin.jvm.internal.o.g(initialValue, "initialValue");
        kotlin.jvm.internal.o.g(targetValue, "targetValue");
        kotlin.jvm.internal.o.g(initialVelocity, "initialVelocity");
        if (this.f377658c == null) {
            this.f377658c = initialVelocity.c();
        }
        v vVar = this.f377658c;
        if (vVar == null) {
            kotlin.jvm.internal.o.o("velocityVector");
            throw null;
        }
        int iB = vVar.b();
        for (int i16 = 0; i16 < iB; i16++) {
            v vVar2 = this.f377658c;
            if (vVar2 == null) {
                kotlin.jvm.internal.o.o("velocityVector");
                throw null;
            }
            vVar2.e(i16, this.f377656a.get(i16).b(j16, initialValue.a(i16), targetValue.a(i16), initialVelocity.a(i16)));
        }
        v vVar3 = this.f377658c;
        if (vVar3 != null) {
            return vVar3;
        }
        kotlin.jvm.internal.o.o("velocityVector");
        throw null;
    }

    @Override // v0.q3
    public long f(v initialValue, v targetValue, v initialVelocity) {
        kotlin.jvm.internal.o.g(initialValue, "initialValue");
        kotlin.jvm.internal.o.g(targetValue, "targetValue");
        kotlin.jvm.internal.o.g(initialVelocity, "initialVelocity");
        Iterator it = ji5.p.l(0, initialValue.b()).iterator();
        long jMax = 0;
        while (it.hasNext()) {
            int iB = ((ph5.x0) it).b();
            jMax = Math.max(jMax, this.f377656a.get(iB).c(initialValue.a(iB), targetValue.a(iB), initialVelocity.a(iB)));
        }
        return jMax;
    }

    @Override // v0.q3
    public v g(long j16, v initialValue, v targetValue, v initialVelocity) {
        kotlin.jvm.internal.o.g(initialValue, "initialValue");
        kotlin.jvm.internal.o.g(targetValue, "targetValue");
        kotlin.jvm.internal.o.g(initialVelocity, "initialVelocity");
        if (this.f377657b == null) {
            this.f377657b = initialValue.c();
        }
        v vVar = this.f377657b;
        if (vVar == null) {
            kotlin.jvm.internal.o.o("valueVector");
            throw null;
        }
        int iB = vVar.b();
        for (int i16 = 0; i16 < iB; i16++) {
            v vVar2 = this.f377657b;
            if (vVar2 == null) {
                kotlin.jvm.internal.o.o("valueVector");
                throw null;
            }
            vVar2.e(i16, this.f377656a.get(i16).e(j16, initialValue.a(i16), targetValue.a(i16), initialVelocity.a(i16)));
        }
        v vVar3 = this.f377657b;
        if (vVar3 != null) {
            return vVar3;
        }
        kotlin.jvm.internal.o.o("valueVector");
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public y3(k0 anim) {
        this(new x3(anim));
        kotlin.jvm.internal.o.g(anim, "anim");
    }
}
