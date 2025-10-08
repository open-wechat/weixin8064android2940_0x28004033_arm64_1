package gf0;

import android.graphics.Bitmap;

/* loaded from: classes6.dex */
public final class g implements Cloneable {

    /* renamed from: d, reason: collision with root package name */
    public final int f237934d;

    /* renamed from: e, reason: collision with root package name */
    public Bitmap f237935e;

    /* renamed from: f, reason: collision with root package name */
    public float f237936f;

    public g(int i16) {
        this.f237934d = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(android.graphics.Canvas r10, android.graphics.Bitmap r11, float r12) {
        /*
            r9 = this;
            java.lang.String r0 = "canvas"
            kotlin.jvm.internal.o.g(r10, r0)
            java.lang.String r0 = "preBitmap"
            kotlin.jvm.internal.o.g(r11, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "draw cacheColorWeight "
            r0.<init>(r1)
            float r1 = r9.f237936f
            r0.append(r1)
            java.lang.String r1 = ", colorWeight:"
            r0.append(r1)
            r0.append(r12)
            java.lang.String r1 = ", cacheFilteredBitmap:"
            r0.append(r1)
            android.graphics.Bitmap r1 = r9.f237935e
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "MicroMsg.FilterItem"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            android.graphics.Bitmap r0 = r9.f237935e
            if (r0 == 0) goto L42
            float r0 = r9.f237936f
            int r0 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r0 != 0) goto L3f
            r0 = 1
            goto L40
        L3f:
            r0 = 0
        L40:
            if (r0 != 0) goto L59
        L42:
            r9.f237936f = r12
            yd0.c r3 = yd0.c.f434831a
            int r5 = r9.f237934d
            int r6 = r11.getWidth()
            int r7 = r11.getHeight()
            float r8 = r9.f237936f
            r4 = r11
            android.graphics.Bitmap r11 = r3.b(r4, r5, r6, r7, r8)
            r9.f237935e = r11
        L59:
            android.graphics.Bitmap r11 = r9.f237935e
            kotlin.jvm.internal.o.d(r11)
            r12 = 0
            r10.drawBitmap(r11, r12, r12, r2)
            java.lang.String r10 = "lxl item draw"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r10, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gf0.g.a(android.graphics.Canvas, android.graphics.Bitmap, float):void");
    }

    public Object clone() {
        return super.clone();
    }
}
