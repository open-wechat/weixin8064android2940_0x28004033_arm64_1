package pt2;

import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;

/* loaded from: classes3.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageCropUI f330621d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ImageCropUI imageCropUI) {
        super(0);
        this.f330621d = imageCropUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00cc  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r21 = this;
            int r0 = com.tencent.mm.plugin.gallery.picker.view.ImageCropUI.E
            r0 = r21
            com.tencent.mm.plugin.gallery.picker.view.ImageCropUI r1 = r0.f330621d
            android.widget.ImageView r2 = r1.Q6()
            int r2 = r2.getWidth()
            android.widget.ImageView r3 = r1.Q6()
            int r3 = r3.getHeight()
            android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.ARGB_8888
            r5 = 0
            android.graphics.Bitmap r6 = com.tencent.mm.sdk.platformtools.x.k(r2, r3, r4, r5)
            java.lang.String r2 = "inc: 8"
            r3 = 8
            java.lang.String r4 = "ImageCropReport"
            r12 = -1
            r13 = 0
            if (r6 != 0) goto L3d
            com.tencent.mm.sdk.platformtools.m2.j(r4, r2, r13)
            com.tencent.mm.plugin.report.service.g0 r14 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r15 = 1361(0x551, double:6.724E-321)
            long r6 = (long) r3
            r19 = 1
            r17 = r6
            r14.B(r15, r17, r19)
            r1.setResult(r12)
            r1.finish()
            goto L78
        L3d:
            android.graphics.Canvas r7 = new android.graphics.Canvas
            r7.<init>(r6)
            android.widget.ImageView r8 = r1.Q6()
            r8.draw(r7)
            r7.setBitmap(r13)
            r7 = 0
            r8 = 0
            int r9 = r6.getWidth()     // Catch: java.lang.Throwable -> L63
            int r10 = r6.getHeight()     // Catch: java.lang.Throwable -> L63
            r11 = 1113587712(0x42600000, float:56.0)
            int r11 = s65.x.a(r1, r11)     // Catch: java.lang.Throwable -> L63
            int r10 = r10 - r11
            r11 = 1
            android.graphics.Bitmap r6 = com.tencent.mm.sdk.platformtools.x.A(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L63
            goto L79
        L63:
            com.tencent.mm.sdk.platformtools.m2.j(r4, r2, r13)
            com.tencent.mm.plugin.report.service.g0 r14 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r15 = 1361(0x551, double:6.724E-321)
            long r6 = (long) r3
            r19 = 1
            r17 = r6
            r14.B(r15, r17, r19)
            r1.setResult(r12)
            r1.finish()
        L78:
            r6 = r13
        L79:
            android.content.Intent r7 = r1.getIntent()
            java.lang.String r8 = "CropImage_bg_vertical"
            java.lang.String r7 = r7.getStringExtra(r8)
            kotlin.jvm.internal.o.d(r7)
            android.content.Intent r9 = r1.getIntent()
            java.lang.String r10 = "CropImage_bg_horizontal"
            java.lang.String r9 = r9.getStringExtra(r10)
            kotlin.jvm.internal.o.d(r9)
            kotlin.jvm.internal.o.d(r6)
            boolean r5 = r1.R6(r7, r6, r5)
            java.lang.String r11 = "MicroMsg.AvatarCropUI"
            if (r5 == 0) goto Lcc
            r5 = 1
            boolean r5 = r1.R6(r9, r6, r5)
            if (r5 == 0) goto Lcc
            android.content.Intent r2 = new android.content.Intent
            r2.<init>()
            r2.putExtra(r8, r7)
            r2.putExtra(r10, r9)
            r1.setResult(r12, r2)
            java.lang.String r2 = "inc: 9"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r2, r13)
            com.tencent.mm.plugin.report.service.g0 r14 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r15 = 1361(0x551, double:6.724E-321)
            r2 = 9
            long r2 = (long) r2
            r19 = 1
            r17 = r2
            r14.B(r15, r17, r19)
            java.lang.String r2 = "finish background crop"
            com.tencent.mm.sdk.platformtools.m2.j(r11, r2, r13)
            goto Le2
        Lcc:
            com.tencent.mm.sdk.platformtools.m2.j(r4, r2, r13)
            com.tencent.mm.plugin.report.service.g0 r2 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r4 = 1361(0x551, double:6.724E-321)
            long r6 = (long) r3
            r8 = 1
            r3 = r2
            r3.B(r4, r6, r8)
            r1.setResult(r12)
            java.lang.String r2 = "background crop error"
            com.tencent.mm.sdk.platformtools.m2.e(r11, r2, r13)
        Le2:
            pt2.b r2 = new pt2.b
            r2.<init>(r1)
            ah0.v.V(r2)
            oh5.f0 r1 = oh5.f0.f319900a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: pt2.c.invoke():java.lang.Object");
    }
}
