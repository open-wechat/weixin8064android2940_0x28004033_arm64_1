package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public class f1 implements x7 {

    /* renamed from: a */
    public final /* synthetic */ long f188900a;

    /* renamed from: b */
    public final /* synthetic */ n0 f188901b;

    /* renamed from: c */
    public final /* synthetic */ g1 f188902c;

    public f1(g1 g1Var, long j16, n0 n0Var) {
        this.f188902c = g1Var;
        this.f188900a = j16;
        this.f188901b = n0Var;
    }

    public void a(Boolean bool) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoList", "isPlaying : " + bool, null);
        if (bool.booleanValue()) {
            return;
        }
        g1.a(this.f188902c, false, this.f188900a);
        j1 j1Var = this.f188901b.f189150r;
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
