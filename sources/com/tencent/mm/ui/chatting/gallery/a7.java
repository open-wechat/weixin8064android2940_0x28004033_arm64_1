package com.tencent.mm.ui.chatting.gallery;

import android.content.DialogInterface;
import com.tencent.mm.ui.base.MMViewPager;

/* loaded from: classes3.dex */
public class a7 implements ym3.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f188793a;

    public a7(ImageGalleryUI imageGalleryUI) {
        this.f188793a = imageGalleryUI;
    }

    @Override // ym3.e
    public void a(DialogInterface dialogInterface) {
    }

    @Override // ym3.e
    public void b(DialogInterface dialogInterface) {
        int i16 = ImageGalleryUI.f188615m4;
        this.f188793a.t8();
    }

    @Override // ym3.e
    public void c(long j16) {
        ImageGalleryUI imageGalleryUI = this.f188793a;
        imageGalleryUI.f188706y = false;
        MMViewPager mMViewPager = imageGalleryUI.f188665o;
        if (mMViewPager != null) {
            mMViewPager.setEnableGalleryScale(false);
            imageGalleryUI.f188665o.setSingleMode(true);
        }
        n0 n0Var = imageGalleryUI.f188641h;
        if (n0Var != null) {
            int iA7 = imageGalleryUI.A7();
            a25.q qVar = n0Var.f189155w;
            a25.o oVarA = qVar.a(iA7);
            if (oVarA != null) {
                oVarA.d(iA7, new b25.k0(true));
            }
            a25.i iVar = qVar.f848c;
            if (iVar != null) {
                iVar.c(true);
            }
        }
    }

    @Override // ym3.e
    public void d(DialogInterface dialogInterface) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "dealWithImageOcr onDialogShow", null);
        int i16 = ImageGalleryUI.f188615m4;
        ImageGalleryUI imageGalleryUI = this.f188793a;
        imageGalleryUI.l9(true);
        n0 n0Var = imageGalleryUI.f188641h;
        if (n0Var != null) {
            int iA7 = imageGalleryUI.A7();
            b25.k0 k0Var = new b25.k0(true);
            a25.q qVar = n0Var.f189155w;
            qVar.getClass();
            a25.o oVarA = qVar.a(iA7);
            if (oVarA != null) {
                oVarA.d(iA7, k0Var);
            }
        }
    }

    @Override // ym3.e
    public void onError(int i16, int i17) {
        int i18 = ImageGalleryUI.f188615m4;
        ImageGalleryUI imageGalleryUI = this.f188793a;
        imageGalleryUI.t8();
        imageGalleryUI.l9(false);
    }
}
