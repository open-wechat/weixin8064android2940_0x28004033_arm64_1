package com.tencent.mm.vfs;

/* loaded from: classes10.dex */
public final class f2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public static final f2 f199609d = new f2();

    public f2() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        x1 fe6 = (x1) obj;
        int iIntValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(fe6, "fe");
        String strG = l2.f199746s;
        if (strG == null) {
            strG = b2.g(System.currentTimeMillis());
        }
        int i16 = ((-65537) & iIntValue) | 4096;
        int i17 = (iIntValue & (-4097)) | 65536;
        if (!fe6.f199922f) {
            String relPath = fe6.f199917a;
            kotlin.jvm.internal.o.f(relPath, "relPath");
            if (!wk5.n0.z(relPath, '/', false, 2, null)) {
                wk5.t tVar = l2.f199736i;
                String name = fe6.f199918b;
                kotlin.jvm.internal.o.f(name, "name");
                wk5.m mVarC = tVar.c(name);
                if (mVarC == null) {
                    return Integer.valueOf(i17);
                }
                if (((String) ((wk5.q) mVarC).a().get(1)).compareTo(strG) >= 0) {
                    i16 = i17;
                }
                return Integer.valueOf(i16);
            }
        }
        return Integer.valueOf(i16);
    }
}
