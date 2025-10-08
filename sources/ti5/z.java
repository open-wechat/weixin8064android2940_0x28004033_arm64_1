package ti5;

/* loaded from: classes14.dex */
public final class z extends r {
    public static /* synthetic */ void b(int i16) {
        Object[] objArr = new Object[3];
        if (i16 != 1) {
            objArr[0] = "what";
        } else {
            objArr[0] = "from";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$4";
        objArr[2] = "isVisible";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // ti5.g0
    public boolean a(ek5.g gVar, q qVar, m mVar, boolean z16) {
        if (qVar == null) {
            b(0);
            throw null;
        }
        if (mVar == null) {
            b(1);
            throw null;
        }
        if (!wj5.i.d(mVar).c0(wj5.i.d(qVar))) {
            return false;
        }
        ((qk5.x) f0.f364878n).getClass();
        return true;
    }
}
