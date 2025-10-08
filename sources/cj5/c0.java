package cj5;

/* loaded from: classes14.dex */
public final class c0 extends ti5.r {
    public static /* synthetic */ void b(int i16) {
        Object[] objArr = new Object[3];
        if (i16 != 1) {
            objArr[0] = "what";
        } else {
            objArr[0] = "from";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$3";
        objArr[2] = "isVisible";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // ti5.g0
    public boolean a(ek5.g gVar, ti5.q qVar, ti5.m mVar, boolean z16) {
        if (qVar == null) {
            b(0);
            throw null;
        }
        if (mVar != null) {
            return d0.b(gVar, qVar, mVar);
        }
        b(1);
        throw null;
    }
}
