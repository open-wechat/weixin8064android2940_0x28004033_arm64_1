package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public class d1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f188856d;

    public d1(e1 e1Var) {
        this.f188856d = e1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        e1 e1Var = this.f188856d;
        g1.a(e1Var.f188877g, !e1Var.f188875e.booleanValue() && e1Var.f188877g.f188934f, e1Var.f188874d);
        j1 j1Var = e1Var.f188876f.f189150r;
        if (j1Var != null) {
            ImageGalleryUI imageGalleryUI = ((f4) j1Var).f188904a;
            if (imageGalleryUI.f188641h == null) {
                return;
            }
            imageGalleryUI.e9(false);
            imageGalleryUI.R8();
            n0 n0Var = imageGalleryUI.f188641h;
            int i16 = g1.f188928o;
            w1 w1Var = n0Var.f189147o;
            if (w1Var != null && n0.M(n0Var.y(i16))) {
                w1Var.f189467h.onPageSelected(i16);
            }
            a25.q qVar = n0Var.f189155w;
            qVar.f849d.onPageSelected(i16);
            a25.i iVar = qVar.f848c;
            if (iVar != null) {
                iVar.a(i16);
            }
        }
    }
}
