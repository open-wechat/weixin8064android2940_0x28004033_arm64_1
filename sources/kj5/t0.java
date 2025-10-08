package kj5;

import kk5.c3;

/* loaded from: classes14.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final t0 f290784d = new t0();

    public t0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ti5.j jVarI = ((c3) obj).w0().i();
        if (jVarI == null) {
            return Boolean.FALSE;
        }
        sj5.g name = jVarI.getName();
        sj5.c cVar = si5.d.f356683g;
        return Boolean.valueOf(kotlin.jvm.internal.o.b(name, cVar.f()) && kotlin.jvm.internal.o.b(ak5.f.c(jVarI), cVar));
    }
}
