package kotlinx.coroutines.internal;

import kotlinx.coroutines.s3;

/* loaded from: classes12.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final q0 f293168d = new q0();

    public q0() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        u0 u0Var = (u0) obj;
        th5.i iVar = (th5.i) obj2;
        if (iVar instanceof s3) {
            s3 s3Var = (s3) iVar;
            Object objU = ((kotlinx.coroutines.u0) s3Var).u(u0Var.f293178a);
            int i16 = u0Var.f293181d;
            u0Var.f293179b[i16] = objU;
            u0Var.f293181d = i16 + 1;
            u0Var.f293180c[i16] = s3Var;
        }
        return u0Var;
    }
}
