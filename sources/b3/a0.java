package b3;

import android.graphics.Typeface;

/* loaded from: classes12.dex */
public final class a0 implements y {
    @Override // b3.y
    public Typeface a(r fontWeight, int i16) {
        kotlin.jvm.internal.o.g(fontWeight, "fontWeight");
        return c(null, fontWeight, i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0063  */
    @Override // b3.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.graphics.Typeface b(b3.s r7, b3.r r8, int r9) {
        /*
            r6 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.o.g(r7, r0)
            java.lang.String r1 = "fontWeight"
            kotlin.jvm.internal.o.g(r8, r1)
            java.lang.String r7 = r7.f11488b
            kotlin.jvm.internal.o.g(r7, r0)
            int r0 = r8.f11487d
            int r0 = r0 / 100
            r1 = 0
            r2 = 1
            r3 = 2
            if (r0 < 0) goto L1c
            if (r0 >= r3) goto L1c
            r4 = r2
            goto L1d
        L1c:
            r4 = r1
        L1d:
            if (r4 == 0) goto L26
            java.lang.String r0 = "-thin"
            java.lang.String r0 = r7.concat(r0)
            goto L64
        L26:
            r4 = 4
            if (r3 > r0) goto L2d
            if (r0 >= r4) goto L2d
            r3 = r2
            goto L2e
        L2d:
            r3 = r1
        L2e:
            if (r3 == 0) goto L37
            java.lang.String r0 = "-light"
            java.lang.String r0 = r7.concat(r0)
            goto L64
        L37:
            if (r0 != r4) goto L3a
            goto L63
        L3a:
            r3 = 5
            if (r0 != r3) goto L44
            java.lang.String r0 = "-medium"
            java.lang.String r0 = r7.concat(r0)
            goto L64
        L44:
            r3 = 6
            r4 = 8
            if (r3 > r0) goto L4d
            if (r0 >= r4) goto L4d
            r3 = r2
            goto L4e
        L4d:
            r3 = r1
        L4e:
            if (r3 == 0) goto L51
            goto L63
        L51:
            if (r4 > r0) goto L59
            r3 = 11
            if (r0 >= r3) goto L59
            r0 = r2
            goto L5a
        L59:
            r0 = r1
        L5a:
            if (r0 == 0) goto L63
            java.lang.String r0 = "-black"
            java.lang.String r0 = r7.concat(r0)
            goto L64
        L63:
            r0 = r7
        L64:
            int r3 = r0.length()
            if (r3 != 0) goto L6c
            r3 = r2
            goto L6d
        L6c:
            r3 = r1
        L6d:
            r4 = 0
            if (r3 == 0) goto L71
            goto L93
        L71:
            android.graphics.Typeface r0 = r6.c(r0, r8, r9)
            android.graphics.Typeface r3 = android.graphics.Typeface.DEFAULT
            int r5 = b3.c.a(r8, r9)
            android.graphics.Typeface r3 = android.graphics.Typeface.create(r3, r5)
            boolean r3 = kotlin.jvm.internal.o.b(r0, r3)
            if (r3 != 0) goto L90
            android.graphics.Typeface r3 = r6.c(r4, r8, r9)
            boolean r3 = kotlin.jvm.internal.o.b(r0, r3)
            if (r3 != 0) goto L90
            r1 = r2
        L90:
            if (r1 == 0) goto L93
            r4 = r0
        L93:
            if (r4 != 0) goto L99
            android.graphics.Typeface r4 = r6.c(r7, r8, r9)
        L99:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.a0.b(b3.s, b3.r, int):android.graphics.Typeface");
    }

    public final Typeface c(String str, r rVar, int i16) {
        boolean z16 = true;
        if (i16 == 0) {
            r rVar2 = r.f11480e;
            if (kotlin.jvm.internal.o.b(rVar, r.f11484i)) {
                if (str == null || str.length() == 0) {
                    Typeface DEFAULT = Typeface.DEFAULT;
                    kotlin.jvm.internal.o.f(DEFAULT, "DEFAULT");
                    return DEFAULT;
                }
            }
        }
        int iA = c.a(rVar, i16);
        if (str != null && str.length() != 0) {
            z16 = false;
        }
        if (z16) {
            Typeface typefaceDefaultFromStyle = Typeface.defaultFromStyle(iA);
            kotlin.jvm.internal.o.f(typefaceDefaultFromStyle, "{\n            Typeface.d\u2026le(targetStyle)\n        }");
            return typefaceDefaultFromStyle;
        }
        Typeface typefaceCreate = Typeface.create(str, iA);
        kotlin.jvm.internal.o.f(typefaceCreate, "{\n            Typeface.c\u2026y, targetStyle)\n        }");
        return typefaceCreate;
    }
}
