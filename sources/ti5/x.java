package ti5;

/* loaded from: classes14.dex */
public final class x extends r {
    public static /* synthetic */ void b(int i16) {
        Object[] objArr = new Object[3];
        if (i16 != 1) {
            objArr[0] = "what";
        } else {
            objArr[0] = "from";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$2";
        objArr[2] = "isVisible";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // ti5.g0
    public boolean a(ek5.g gVar, q qVar, m mVar, boolean z16) {
        m mVarI;
        if (qVar == null) {
            b(0);
            throw null;
        }
        if (mVar == null) {
            b(1);
            throw null;
        }
        if (f0.f364865a.a(gVar, qVar, mVar, z16)) {
            if (gVar == f0.f364876l) {
                return true;
            }
            if (gVar != f0.f364875k && (mVarI = wj5.i.i(qVar, g.class)) != null && (gVar instanceof ek5.h)) {
                return ((ek5.e) ((ek5.h) gVar)).f221962a.a().equals(mVarI.a());
            }
        }
        return false;
    }
}
