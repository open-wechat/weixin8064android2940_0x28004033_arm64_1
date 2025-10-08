package com.tencent.mm.plugin.fav.ui;

import wq4.il0;

/* loaded from: classes7.dex */
public class x5 {

    /* renamed from: a, reason: collision with root package name */
    public String f95908a;

    /* renamed from: b, reason: collision with root package name */
    public String f95909b;

    /* renamed from: c, reason: collision with root package name */
    public String f95910c;

    /* renamed from: d, reason: collision with root package name */
    public String f95911d;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0614 A[PHI: r22
  0x0614: PHI (r22v7 java.util.Iterator) = 
  (r22v3 java.util.Iterator)
  (r22v4 java.util.Iterator)
  (r22v4 java.util.Iterator)
  (r22v5 java.util.Iterator)
  (r22v8 java.util.Iterator)
 binds: [B:251:0x0799, B:243:0x0759, B:233:0x0740, B:220:0x06cc, B:192:0x0612] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.mm.plugin.fav.ui.x5 a(android.content.Context r23, vz1.d2 r24) {
        /*
            Method dump skipped, instructions count: 2268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.fav.ui.x5.a(android.content.Context, vz1.d2):com.tencent.mm.plugin.fav.ui.x5");
    }

    public static String b(il0 il0Var) {
        if (il0Var != null) {
            return il0Var.f401695o;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSendLogic", "getPoiname but locItem is null", null);
        return "";
    }

    public static boolean c(String str) {
        com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = com.tencent.mm.vfs.e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (z2VarO.a()) {
            return z2VarO.f199952a.B(z2VarO.f199953b);
        }
        return false;
    }

    public static void d(x5 x5Var, String str) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(vz1.o1.F());
        if (str == null) {
            str = "";
        }
        sb6.append(rj.k.g(str.getBytes()));
        String string = sb6.toString();
        if (c(string)) {
            x5Var.f95910c = string;
        }
    }
}
