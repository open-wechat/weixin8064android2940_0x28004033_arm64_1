package oe2;

import android.graphics.Bitmap;
import android.text.TextUtils;

/* loaded from: classes10.dex */
public final class i0 extends d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(t4 maxSize) {
        super(maxSize.f319114d);
        kotlin.jvm.internal.o.g(maxSize, "maxSize");
    }

    @Override // com.tencent.mm.loader.cache.memory.e
    public rj0.g a(sj0.a url, nj0.a aVar) {
        String strB;
        kotlin.jvm.internal.o.g(url, "url");
        String strB2 = b(url, aVar);
        mn0.h hVar = this.f318910a;
        Bitmap bitmap = (Bitmap) hVar.get(strB2);
        rj0.g gVar = bitmap != null ? new rj0.g(bitmap) : null;
        if (gVar != null) {
            return gVar;
        }
        Object obj = url.f356742a;
        if (!(((q3) obj) instanceof w)) {
            obj = null;
        }
        q3 q3Var = (q3) obj;
        if (q3Var != null) {
            w wVar = (w) q3Var;
            if (!TextUtils.equals(wVar.f319135e, wVar.f319139i)) {
                oh5.g gVar2 = wVar.f319141n;
                if (aVar == null || (strB = aVar.b((String) ((oh5.n) gVar2).getValue())) == null) {
                    strB = (String) ((oh5.n) gVar2).getValue();
                }
                Bitmap bitmap2 = (Bitmap) hVar.get(strB);
                if (bitmap2 != null) {
                    return new rj0.g(bitmap2);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x003d  */
    @Override // com.tencent.mm.loader.cache.memory.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String b(sj0.a r5, nj0.a r6) {
        /*
            r4 = this;
            java.lang.String r6 = super.b(r5, r6)
            if (r5 == 0) goto L11
            java.lang.Object r5 = r5.f356742a
            oe2.q3 r5 = (oe2.q3) r5
            if (r5 == 0) goto L11
            oe2.a r5 = (oe2.a) r5
            ij0.i r5 = r5.f318883d
            goto L12
        L11:
            r5 = 0
        L12:
            if (r5 == 0) goto L3d
            int r0 = r5.f270489e
            int r5 = r5.f270490f
            int r0 = r0 + r5
            int r0 = r0 / 2
            r5 = 1000(0x3e8, float:1.401E-42)
            r1 = 1
            r2 = 0
            if (r1 > r0) goto L25
            if (r0 >= r5) goto L25
            r3 = r1
            goto L26
        L25:
            r3 = r2
        L26:
            if (r3 == 0) goto L2b
            java.lang.String r5 = "SMALL"
            goto L3f
        L2b:
            r3 = 2000(0x7d0, float:2.803E-42)
            if (r5 > r0) goto L32
            if (r0 >= r3) goto L32
            goto L33
        L32:
            r1 = r2
        L33:
            if (r1 == 0) goto L38
            java.lang.String r5 = "MEDIUM"
            goto L3f
        L38:
            if (r0 <= r3) goto L3d
            java.lang.String r5 = "LARGE"
            goto L3f
        L3d:
            java.lang.String r5 = ""
        L3f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r6)
            r6 = 95
            r0.append(r6)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: oe2.i0.b(sj0.a, nj0.a):java.lang.String");
    }
}
