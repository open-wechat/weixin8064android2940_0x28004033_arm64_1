package com.tencent.mm.plugin.multitalk.model;

/* loaded from: classes13.dex */
public final class l3 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p3 f141237d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f141238e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f141239f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f141240g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(p3 p3Var, b0 b0Var, int i16, String str) {
        super(3);
        this.f141237d = p3Var;
        this.f141238e = b0Var;
        this.f141239f = i16;
        this.f141240g = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00da  */
    @Override // di5.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r21, java.lang.Object r22, java.lang.Object r23) {
        /*
            r20 = this;
            r0 = r20
            r1 = r21
            java.nio.ByteBuffer r1 = (java.nio.ByteBuffer) r1
            r2 = r22
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r3 = r23
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.String r4 = "byteBuffer"
            kotlin.jvm.internal.o.g(r1, r4)
            com.tencent.mm.plugin.multitalk.model.p3 r4 = r0.f141237d
            java.lang.String r5 = r4.f141275j
            boolean r5 = r4.f(r5)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            boolean r6 = r5.booleanValue()
            if (r6 == 0) goto L2e
            goto L2f
        L2e:
            r5 = 0
        L2f:
            if (r5 == 0) goto Le3
            int r11 = r0.f141239f
            java.lang.String r9 = r0.f141240g
            r5.booleanValue()
            int r5 = r4.f141274i
            com.tencent.mm.plugin.multitalk.model.b0 r7 = r0.f141238e
            com.tencent.mm.plugin.multitalk.model.a0 r8 = r7.e(r5)
            if (r8 == 0) goto Le3
            java.lang.System.currentTimeMillis()
            com.tencent.mm.plugin.multitalk.model.h3 r5 = r4.f141269d
            android.graphics.Bitmap r6 = r5.f141194d
            if (r6 == 0) goto L5c
            int r6 = r6.getWidth()
            if (r6 != r2) goto L5c
            android.graphics.Bitmap r6 = r5.f141194d
            kotlin.jvm.internal.o.d(r6)
            int r6 = r6.getHeight()
            if (r6 == r3) goto Lc6
        L5c:
            android.graphics.Bitmap$Config r6 = android.graphics.Bitmap.Config.ARGB_8888
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            r10.add(r6)
            java.lang.ThreadLocal r6 = je0.c.f279565a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r10.add(r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r10.add(r2)
            java.lang.Object r2 = new java.lang.Object
            r2.<init>()
            java.util.Collections.reverse(r10)
            java.lang.Object[] r13 = r10.toArray()
            java.lang.String r14 = "com/tencent/mm/plugin/multitalk/model/VideoDisplayDataMuxer"
            java.lang.String r15 = "refreshBitmap"
            java.lang.String r16 = "(Lcom/tencent/mm/plugin/multitalk/model/VideoDisplayDataMuxer$BitmapHolder;Ljava/nio/ByteBuffer;II)V"
            java.lang.String r17 = "android/graphics/Bitmap_EXEC_"
            java.lang.String r18 = "createBitmap"
            java.lang.String r19 = "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;"
            r12 = r2
            ie0.a.d(r12, r13, r14, r15, r16, r17, r18, r19)
            r3 = 0
            java.lang.Object r3 = r10.get(r3)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r6 = 1
            java.lang.Object r6 = r10.get(r6)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r12 = 2
            java.lang.Object r10 = r10.get(r12)
            android.graphics.Bitmap$Config r10 = (android.graphics.Bitmap.Config) r10
            android.graphics.Bitmap r3 = android.graphics.Bitmap.createBitmap(r3, r6, r10)
            java.lang.String r14 = "com/tencent/mm/plugin/multitalk/model/VideoDisplayDataMuxer"
            java.lang.String r15 = "refreshBitmap"
            java.lang.String r16 = "(Lcom/tencent/mm/plugin/multitalk/model/VideoDisplayDataMuxer$BitmapHolder;Ljava/nio/ByteBuffer;II)V"
            java.lang.String r17 = "android/graphics/Bitmap_EXEC_"
            java.lang.String r18 = "createBitmap"
            java.lang.String r19 = "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;"
            r12 = r2
            r13 = r3
            ie0.a.e(r12, r13, r14, r15, r16, r17, r18, r19)
            r5.f141194d = r3
        Lc6:
            android.graphics.Bitmap r2 = r5.f141194d
            if (r2 == 0) goto Lcd
            r2.copyPixelsFromBuffer(r1)
        Lcd:
            java.lang.System.currentTimeMillis()
            r5.f141193c = r11
            int r1 = r4.f141274i
            r5.f141192b = r1
            android.graphics.Bitmap r10 = r5.f141194d
            if (r10 == 0) goto Le3
            com.tencent.mm.plugin.multitalk.model.k3 r1 = new com.tencent.mm.plugin.multitalk.model.k3
            r6 = r1
            r6.<init>(r7, r8, r9, r10, r11)
            zs4.b.g(r1)
        Le3:
            oh5.f0 r1 = oh5.f0.f319900a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitalk.model.l3.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
