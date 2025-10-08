package com.tencent.mm.ui.chatting.gallery;

import android.content.res.Resources;

/* loaded from: classes3.dex */
public class p6 implements zx4.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189247a;

    public p6(ImageGalleryUI imageGalleryUI) {
        this.f189247a = imageGalleryUI;
    }

    public void a(long j16, Object obj) throws Resources.NotFoundException {
        zx4.b bVar = (zx4.b) obj;
        xm3.p pVar = bVar.f448031a;
        if (pVar == null) {
            return;
        }
        ImageGalleryUI imageGalleryUI = this.f189247a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "searchImagePreview onCallback currentMsgId: %d, opImageType: %d, result.msgId: %d, success: %b, resultCode: %d, searchImageWording: %s, errCode: %d, errMsg: %s", Long.valueOf(imageGalleryUI.E), Integer.valueOf(pVar.f425356a), Long.valueOf(bVar.f448032b), Boolean.valueOf(pVar.f425358c), Integer.valueOf(bVar.f448033c), pVar.f425366k, Integer.valueOf(pVar.f425360e), pVar.f425361f);
        if (pVar.f425356a == 2 && imageGalleryUI.E == bVar.f448032b) {
            if (pVar.f425358c && bVar.f448033c == 2 && (!com.tencent.mm.sdk.platformtools.x8.K0(pVar.f425366k))) {
                imageGalleryUI.f188671p2 = pVar;
                imageGalleryUI.f188663n2.i(3, 1);
                imageGalleryUI.f188663n2.g(3, new z5(this));
            } else {
                if (bVar.f448033c != 3) {
                    imageGalleryUI.f188663n2.i(3, 2);
                    imageGalleryUI.d7(3, false);
                    return;
                }
                zx4.t tVar = imageGalleryUI.f188663n2;
                tVar.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageScanButtonStatusManager", "disableAction type: %d", 1);
                zx4.i iVar = (zx4.i) tVar.f448126b.get(1);
                if (iVar != null) {
                    ((zx4.j) iVar).f448077b = false;
                }
                tVar.f448127c.put(1, 2);
                imageGalleryUI.f188663n2.i(1, 5);
                imageGalleryUI.f188663n2.i(3, 2);
                imageGalleryUI.d7(3, false);
            }
        }
    }

    public void b(long j16, String str) {
        com.tencent.mm.storage.i8 i8VarY;
        ImageGalleryUI imageGalleryUI = this.f189247a;
        n0 n0Var = imageGalleryUI.f188641h;
        if (n0Var == null || (i8VarY = n0Var.y(imageGalleryUI.M3)) == null) {
            return;
        }
        boolean zE4 = com.tencent.mm.storage.d3.E4(i8VarY.V0());
        long jP0 = i8VarY.P0();
        int i16 = zE4 ? 2 : 1;
        imageGalleryUI.R7(i8VarY, zE4);
        String strV0 = zE4 ? i8VarY.V0() : "";
        zx4.f fVar = imageGalleryUI.U2.f448071c;
        if (fVar != null) {
            String strValueOf = String.valueOf(System.currentTimeMillis());
            kotlin.jvm.internal.o.g(strValueOf, "<set-?>");
            fVar.f448053a = strValueOf;
            fVar.f448055c = jP0;
            fVar.f448054b = 67;
            fVar.f448056d = i16;
            if (strV0 == null) {
                strV0 = "";
            }
            fVar.f448057e = strV0;
            if (str == null) {
                str = "";
            }
            fVar.f448058f = str;
        }
    }
}
