package com.tencent.mm.ui.chatting.gallery;

import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.GalleryTranslateReportStruct;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class l5 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189096d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f189097e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189098f;

    public l5(ImageGalleryUI imageGalleryUI, com.tencent.mm.storage.i8 i8Var, ArrayList arrayList) {
        this.f189098f = imageGalleryUI;
        this.f189096d = i8Var;
        this.f189097e = arrayList;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        int i16;
        tw4.g4 g4Var2;
        boolean zBooleanValue;
        boolean z16;
        g4Var.clear();
        com.tencent.mm.storage.i8 i8Var = this.f189096d;
        boolean zE = nt0.s9.e(i8Var);
        ArrayList arrayList = this.f189097e;
        ImageGalleryUI imageGalleryUI = this.f189098f;
        if (zE) {
            int i17 = ImageGalleryUI.f188615m4;
            if (!imageGalleryUI.X8() || com.tencent.mm.storage.d3.F3(imageGalleryUI.f188629e)) {
                return;
            }
            g4Var.g(5, imageGalleryUI.getString(R.string.b2b), R.raw.icons_outlined_chats);
            arrayList.add(6);
            return;
        }
        if (!nt0.s9.x(i8Var) && !nt0.s9.B(i8Var)) {
            String string = (n0.M(i8Var) || n0.H(i8Var) || n0.L(i8Var)) ? imageGalleryUI.getString(R.string.i89) : (n0.O(i8Var) || n0.N(i8Var)) ? !i8Var.P2() ? imageGalleryUI.getString(R.string.i8d) : null : imageGalleryUI.getString(R.string.i8c);
            if (!i8Var.P2()) {
                g4Var.g(1, string, R.raw.icons_outlined_download);
                arrayList.add(4);
            }
        }
        if (n0.M(i8Var) || n0.L(i8Var)) {
            if (imageGalleryUI.f188713z2 != 1) {
                g4Var.g(6, imageGalleryUI.getString(R.string.b2d), R.raw.icons_outlined_pencil);
                arrayList.add(5);
            }
        }
        int i18 = ImageGalleryUI.f188615m4;
        imageGalleryUI.getClass();
        if (((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).fa() && i8Var.L2() && !imageGalleryUI.f188693v) {
            wx4.n nVar = imageGalleryUI.f188668p;
            long j16 = imageGalleryUI.f188642h2;
            if (nVar.f418056v != j16 || j16 == 0) {
                nVar.f418056v = j16;
                Boolean boolValueOf = Boolean.valueOf(((vt.f0) ((wt.d0) bv4.n0.c(wt.d0.class))).aa(wt.c0.f416957h));
                nVar.f418057w = boolValueOf;
                kotlin.jvm.internal.o.d(boolValueOf);
                zBooleanValue = boolValueOf.booleanValue();
            } else {
                Boolean bool = nVar.f418057w;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    z16 = false;
                    i16 = 1;
                    g4Var.k(22, imageGalleryUI.getString(R.string.o0b), R.raw.floating_window_regular, imageGalleryUI.getResources().getColor(R.color.abw), z16, false);
                    arrayList.add(10);
                }
            }
            z16 = zBooleanValue;
            i16 = 1;
            g4Var.k(22, imageGalleryUI.getString(R.string.o0b), R.raw.floating_window_regular, imageGalleryUI.getResources().getColor(R.color.abw), z16, false);
            arrayList.add(10);
        } else {
            i16 = 1;
        }
        if (!imageGalleryUI.X8() || imageGalleryUI.Y2 == null || com.tencent.mm.storage.d3.F3(imageGalleryUI.f188629e)) {
            g4Var2 = g4Var;
        } else {
            g4Var2 = g4Var;
            g4Var2.g(5, imageGalleryUI.getString(R.string.b2b), R.raw.icons_outlined_chats);
            arrayList.add(6);
        }
        if (imageGalleryUI.f188679r2 && !imageGalleryUI.X && !imageGalleryUI.g8()) {
            g4Var2.g(20, imageGalleryUI.getString(R.string.n6q), R.raw.icons_filled_photowall);
            arrayList.add(7);
        }
        if ((com.tencent.mm.plugin.scanner.j1.f149416c || imageGalleryUI.V7(i16)) && !com.tencent.mm.sdk.platformtools.x8.K0(imageGalleryUI.o2())) {
            g4Var2.g(7, imageGalleryUI.getString(R.string.b2f), R.raw.icons_outlined_translate);
            GalleryTranslateReportStruct galleryTranslateReportStruct = new GalleryTranslateReportStruct();
            galleryTranslateReportStruct.f55480d = imageGalleryUI.F2 == 2 ? 1L : 0L;
            galleryTranslateReportStruct.f55481e = 2L;
            galleryTranslateReportStruct.f55482f = 4L;
            com.tencent.mm.storage.i8 i8VarW = imageGalleryUI.f188641h.w();
            imageGalleryUI.getClass();
            com.tencent.mm.modelimage.e0 e0VarV = w1.v(i8VarW);
            if (e0VarV != null) {
                galleryTranslateReportStruct.q(e0VarV.f());
                galleryTranslateReportStruct.p(e0VarV.d());
            }
            galleryTranslateReportStruct.k();
            arrayList.add(8);
        }
        if (imageGalleryUI.D2) {
            g4Var2.g(12, imageGalleryUI.getString(R.string.b2c), R.raw.icons_outlined_ocr);
            boolean zE4 = com.tencent.mm.storage.d3.E4(i8Var.V0());
            ym3.d dVar = imageGalleryUI.f188657l3;
            if (zE4) {
                i16 = 2;
            }
            ((qn3.o) dVar).a(2, i16, imageGalleryUI.E2);
        }
    }
}
