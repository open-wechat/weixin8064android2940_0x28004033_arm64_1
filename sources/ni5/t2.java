package ni5;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

/* loaded from: classes14.dex */
public final class t2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ u2 f311772d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(u2 u2Var) {
        super(0);
        this.f311772d = u2Var;
    }

    @Override // di5.a
    public Object invoke() {
        ji5.k kVar;
        u2 u2Var = this.f311772d;
        ti5.l1 l1VarH = u2Var.h();
        boolean z16 = l1VarH instanceof ti5.r1;
        k0 k0Var = u2Var.f311778d;
        if (z16 && kotlin.jvm.internal.o.b(o4.g(k0Var.l()), l1VarH) && k0Var.l().j() == ti5.c.FAKE_OVERRIDE) {
            ti5.m mVarE = k0Var.l().e();
            kotlin.jvm.internal.o.e(mVarE, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            Class clsK = o4.k((ti5.g) mVarE);
            if (clsK != null) {
                return clsK;
            }
            throw new a4("Cannot determine receiver Java type of inherited declaration: " + l1VarH);
        }
        oi5.k kVarI = k0Var.i();
        boolean z17 = kVarI instanceof oi5.r0;
        int i16 = u2Var.f311779e;
        if (!z17) {
            if (!(kVarI instanceof oi5.q0)) {
                return (Type) kVarI.a().get(i16);
            }
            Class[] clsArr = (Class[]) ((Collection) ((ArrayList) ((oi5.q0) kVarI).f320135d).get(i16)).toArray(new Class[0]);
            return u2.f(u2Var, (Type[]) Arrays.copyOf(clsArr, clsArr.length));
        }
        ji5.k[] kVarArr = ((oi5.r0) kVarI).f320141e;
        if (i16 >= 0 && i16 < kVarArr.length) {
            kVar = kVarArr[i16];
        } else {
            if (kVarArr.length == 0) {
                kVar = new ji5.k(i16, i16);
            } else {
                int length = (i16 - kVarArr.length) + ((ji5.k) ph5.z.a0(kVarArr)).f280343e + 1;
                kVar = new ji5.k(length, length);
            }
        }
        Type[] typeArr = (Type[]) ph5.n0.A0(kVarI.a(), kVar).toArray(new Type[0]);
        return u2.f(u2Var, (Type[]) Arrays.copyOf(typeArr, typeArr.length));
    }
}
