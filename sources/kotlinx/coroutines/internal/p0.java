package kotlinx.coroutines.internal;

import kotlinx.coroutines.s3;

/* loaded from: classes12.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final p0 f293164d = new p0();

    public p0() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s3 s3Var = (s3) obj;
        th5.i iVar = (th5.i) obj2;
        if (s3Var != null) {
            return s3Var;
        }
        if (iVar instanceof s3) {
            return (s3) iVar;
        }
        return null;
    }
}
