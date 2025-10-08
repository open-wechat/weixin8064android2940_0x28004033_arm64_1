package com.google.protobuf;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* loaded from: classes14.dex */
public final class ga {

    /* renamed from: b, reason: collision with root package name */
    public static final ga f26759b;

    /* renamed from: a, reason: collision with root package name */
    public final oa f26760a;

    static {
        int i16 = oa.f26985b;
        f26759b = new ga(true, na.f26956a);
    }

    public ga(boolean z16, oa oaVar) {
        this.f26760a = oaVar;
    }

    public static void c(int i16, int i17, List list, ha haVar) throws IOException {
        int iF;
        for (Object obj : list) {
            haVar.c(String.valueOf(i16));
            haVar.c(": ");
            int i18 = i17 & 7;
            if (i18 == 0) {
                haVar.c(ia.d(((Long) obj).longValue()));
            } else if (i18 == 1) {
                haVar.c(String.format(null, "0x%016x", (Long) obj));
            } else if (i18 == 2) {
                try {
                    y yVar = (y) obj;
                    sa saVarB = wa.b();
                    try {
                        d0 d0VarN = yVar.n();
                        do {
                            iF = d0VarN.F();
                            if (iF == 0) {
                                break;
                            }
                        } while (saVarB.e(iF, d0VarN));
                        d0VarN.a(0);
                        wa waVarBuild = saVarB.build();
                        haVar.c("{");
                        haVar.a();
                        haVar.f26786b.append("  ");
                        d(waVarBuild, haVar);
                        haVar.b();
                        haVar.c("}");
                    } catch (y6 e16) {
                        throw e16;
                    } catch (IOException e17) {
                        throw new RuntimeException("Reading from a ByteString threw an IOException (should never happen).", e17);
                    }
                } catch (y6 unused) {
                    haVar.c("\"");
                    Logger logger = ia.f26817a;
                    haVar.c(ma.a((y) obj));
                    haVar.c("\"");
                }
            } else if (i18 == 3) {
                d((wa) obj, haVar);
            } else {
                if (i18 != 5) {
                    StringBuilder sb6 = new StringBuilder(20);
                    sb6.append("Bad tag: ");
                    sb6.append(i17);
                    throw new IllegalArgumentException(sb6.toString());
                }
                haVar.c(String.format(null, "0x%08x", (Integer) obj));
            }
            haVar.a();
        }
    }

    public static void d(wa waVar, ha haVar) {
        for (Map.Entry entry : waVar.f27268d.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            ua uaVar = (ua) entry.getValue();
            c(iIntValue, 0, uaVar.f27202a, haVar);
            c(iIntValue, 5, uaVar.f27203b, haVar);
            c(iIntValue, 1, uaVar.f27204c, haVar);
            c(iIntValue, 2, uaVar.f27205d, haVar);
            for (wa waVar2 : uaVar.f27206e) {
                haVar.c(((Integer) entry.getKey()).toString());
                haVar.c(" {");
                haVar.a();
                haVar.f26786b.append("  ");
                d(waVar2, haVar);
                haVar.b();
                haVar.c("}");
                haVar.a();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0080 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.google.protobuf.r8 r7, com.google.protobuf.ha r8) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.ga.a(com.google.protobuf.r8, com.google.protobuf.ha):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(com.google.protobuf.b4 r7, java.lang.Object r8, com.google.protobuf.ha r9) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 396
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.ga.b(com.google.protobuf.b4, java.lang.Object, com.google.protobuf.ha):void");
    }
}
