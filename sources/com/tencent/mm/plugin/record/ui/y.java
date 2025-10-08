package com.tencent.mm.plugin.record.ui;

import android.graphics.Bitmap;

/* loaded from: classes7.dex */
public class y extends oh3.b2 implements e0 {
    @Override // com.tencent.mm.plugin.record.ui.e0
    public Bitmap a(d0 d0Var) {
        return i(d0Var.f146151a, d0Var.f146153c, d0Var.f146152b);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b4  */
    @Override // com.tencent.mm.plugin.record.ui.e0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.graphics.Bitmap b(com.tencent.mm.plugin.record.ui.c0 r18) throws java.lang.Throwable {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            wq4.zk0 r2 = r1.f146138a
            java.lang.String r3 = r1.f146140c
            long r4 = r1.f146139b
            boolean r6 = r1.f146142e
            int r1 = r1.f146141d
            boolean r7 = eo.i.b()
            if (r7 != 0) goto L23
            android.content.Context r1 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r1 = r1.getResources()
            r7 = 2131235339(0x7f08120b, float:1.808687E38)
            android.graphics.Bitmap r1 = com.tencent.mm.graphics.e.e(r1, r7)
            goto Lb5
        L23:
            r7 = 1
            java.lang.String r8 = oh3.g2.t(r2, r3, r4, r7)
            boolean r9 = com.tencent.mm.sdk.platformtools.x8.K0(r8)
            r10 = 0
            if (r9 != 0) goto Lb4
            boolean r9 = com.tencent.mm.vfs.w6.k(r8)
            if (r9 != 0) goto L37
            goto Lb4
        L37:
            rj.j r9 = r0.f319635e
            mn0.h r9 = (mn0.h) r9
            java.lang.Object r11 = r9.get(r8)
            android.graphics.Bitmap r11 = (android.graphics.Bitmap) r11
            if (r11 == 0) goto L46
            r1 = r11
            goto Lb5
        L46:
            if (r6 == 0) goto L4a
            goto Lb4
        L4a:
            com.tencent.mm.graphics.MMBitmapFactory$Options r11 = new com.tencent.mm.graphics.MMBitmapFactory$Options
            r11.<init>()
            r11.inJustDecodeBounds = r7
            android.graphics.Bitmap r12 = com.tencent.mm.graphics.e.d(r8, r11)
            java.lang.String r13 = "MicroMsg.RecordMsgImgService"
            if (r12 == 0) goto L65
            java.lang.String r14 = "bitmap recycle %s"
            java.lang.Object[] r15 = new java.lang.Object[]{r12}
            com.tencent.mm.sdk.platformtools.m2.j(r13, r14, r15)
            r12.recycle()
        L65:
            int r12 = r11.outHeight
            int r14 = r11.outWidth
            if (r14 <= r1) goto L6e
            int r12 = r12 * r1
            int r12 = r12 / r14
            r14 = r1
        L6e:
            int r14 = java.lang.Math.max(r7, r14)
            int r7 = java.lang.Math.max(r7, r12)
            if (r14 <= r1) goto L7f
            int r7 = r11.outHeight
            int r7 = r7 * r1
            int r11 = r11.outWidth
            int r7 = r7 / r11
            goto L80
        L7f:
            r1 = r14
        L80:
            int r11 = com.tencent.mm.sdk.platformtools.l.a(r8)
            r12 = 90
            if (r11 == r12) goto L92
            r12 = 270(0x10e, float:3.78E-43)
            if (r11 != r12) goto L8d
            goto L92
        L8d:
            r16 = r7
            r7 = r1
            r1 = r16
        L92:
            r12 = 0
            android.graphics.Bitmap r1 = com.tencent.mm.sdk.platformtools.x.O(r8, r1, r7, r12)
            if (r1 != 0) goto Lab
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r7 = "extractThumbNail fail, temBmp is null, filePath = "
            r1.<init>(r7)
            r1.append(r8)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r13, r1, r10)
            goto Lb4
        Lab:
            float r7 = (float) r11
            android.graphics.Bitmap r1 = com.tencent.mm.sdk.platformtools.x.s0(r1, r7)
            r9.put(r8, r1)
            goto Lb5
        Lb4:
            r1 = r10
        Lb5:
            if (r1 != 0) goto Lc4
            if (r6 != 0) goto Lc4
            java.lang.String r6 = r2.T
            boolean r6 = r0.f(r6, r3, r4)
            if (r6 == 0) goto Lc4
            oh3.g2.O(r2, r3, r4, r6)
        Lc4:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.record.ui.y.b(com.tencent.mm.plugin.record.ui.c0):android.graphics.Bitmap");
    }

    @Override // com.tencent.mm.plugin.record.ui.e0
    public void c(b0 b0Var) throws Throwable {
        e(b0Var.f146128a, b0Var.f146129b, b0Var.f146131d, b0Var.f146130c, b0Var.f146132e, b0Var.f146133f, b0Var.f146134g);
    }
}
