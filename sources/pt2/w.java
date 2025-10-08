package pt2;

import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;
import com.tencent.mm.plugin.gallery.picker.view.WxMediaCropLayout;

/* loaded from: classes3.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ImageCropUI f330708d;

    /* renamed from: e */
    public final /* synthetic */ WxMediaCropLayout f330709e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(ImageCropUI imageCropUI, WxMediaCropLayout wxMediaCropLayout) {
        super(0);
        this.f330708d = imageCropUI;
        this.f330709e = wxMediaCropLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x002e  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() throws java.io.IOException {
        /*
            r11 = this;
            int r0 = com.tencent.mm.plugin.gallery.picker.view.ImageCropUI.E
            com.tencent.mm.plugin.gallery.picker.view.ImageCropUI r0 = r11.f330708d
            java.lang.String r1 = r0.O6()
            java.lang.String r2 = "access$getImgPath(...)"
            kotlin.jvm.internal.o.f(r1, r2)
            android.graphics.BitmapFactory$Options r1 = com.tencent.mm.sdk.platformtools.x.j0(r1)
            r2 = 0
            if (r1 == 0) goto L2e
            int r3 = r1.outWidth
            if (r3 <= 0) goto L1e
            int r3 = r1.outHeight
            if (r3 <= 0) goto L1e
            r3 = 1
            goto L1f
        L1e:
            r3 = 0
        L1f:
            if (r3 == 0) goto L22
            goto L23
        L22:
            r1 = r2
        L23:
            if (r1 == 0) goto L2e
            int r3 = r1.outWidth
            int r1 = r1.outHeight
            int[] r1 = new int[]{r3, r1}
            goto L2f
        L2e:
            r1 = r2
        L2f:
            if (r1 != 0) goto L53
            java.lang.String r1 = "MicroMsg.AvatarCropUI"
            java.lang.String r3 = "load matting img info error"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r3, r2)
            java.lang.String r1 = "inc: 8"
            java.lang.String r3 = "ImageCropReport"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r2)
            com.tencent.mm.plugin.report.service.g0 r4 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r5 = 1361(0x551, double:6.724E-321)
            r1 = 8
            long r7 = (long) r1
            r9 = 1
            r4.B(r5, r7, r9)
            r1 = -1
            r0.setResult(r1)
            r0.finish()
            goto L69
        L53:
            r0.f130094y = r1
            java.lang.String r1 = r0.O6()
            int r1 = com.tencent.mm.sdk.platformtools.l.a(r1)
            r0.f130092w = r1
            pt2.v r1 = new pt2.v
            com.tencent.mm.plugin.gallery.picker.view.WxMediaCropLayout r2 = r11.f330709e
            r1.<init>(r2, r0)
            ah0.v.V(r1)
        L69:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: pt2.w.invoke():java.lang.Object");
    }
}
