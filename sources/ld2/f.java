package ld2;

import md2.k4;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f297606a = new f();

    /* renamed from: b, reason: collision with root package name */
    public static final com.tencent.mm.sdk.platformtools.u2 f297607b;

    /* renamed from: c, reason: collision with root package name */
    public static final oh5.g f297608c;

    static {
        com.tencent.mm.sdk.platformtools.m2.j("BlurAvatarUtil", "initMemoryTrim", null);
        rh.i.f345935c.c(new b());
        f297607b = new com.tencent.mm.sdk.platformtools.u2(5);
        f297608c = oh5.h.a(c.f297573d);
    }

    public static final void a(f fVar, String str) {
        fVar.getClass();
        try {
            com.tencent.mm.sdk.platformtools.u2 u2Var = f297607b;
            int size = u2Var.size();
            k4.f304092a.M2("BlurAvatarUtil", str + " cache Size:" + size);
            if (size > 0) {
                u2Var.c(-1);
            }
        } catch (Exception e16) {
            j42.c.a(e16, "BlurAvatarUtil-memoryTrim");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b(java.lang.String r10, java.lang.String r11, android.view.View r12, di5.l r13) {
        /*
            Method dump skipped, instructions count: 583
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ld2.f.b(java.lang.String, java.lang.String, android.view.View, di5.l):boolean");
    }
}
